<template>
  <div class="page">
    <div class="page-header">
      <h1 class="page-title">提交工单</h1>
      <p class="page-description">当 AI 回答无法解决问题时，可以提交工单给管理员处理。</p>
    </div>

    <el-alert
      v-if="fromAi"
      title="该工单来自 AI 服务台未解决问题，请补充问题背景，便于管理员处理。"
      type="info"
      show-icon
      :closable="false"
    />

    <el-card shadow="never">
      <el-form :model="form" label-width="100px" class="ticket-form">
        <el-form-item label="工单标题" required>
          <el-input v-model="form.title" placeholder="例如：无法登录 VPN" />
        </el-form-item>

        <el-form-item label="问题描述" required>
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="6"
            placeholder="请描述问题现象、影响范围和你已经尝试过的操作"
          />
        </el-form-item>

        <el-form-item label="问题分类">
          <el-select v-model="form.categoryId" placeholder="请选择分类" clearable>
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="优先级" required>
          <el-select v-model="form.priority">
            <el-option label="低" value="LOW" />
            <el-option label="中" value="MEDIUM" />
            <el-option label="高" value="HIGH" />
            <el-option label="紧急" value="URGENT" />
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" :loading="submitting" @click="submitTicket">
            提交
          </el-button>
          <el-button @click="router.push('/employee/tickets')">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getCategories } from '../../api/category'
import { getFeedbackById } from '../../api/feedback'
import { createTicket } from '../../api/ticket'
import { EMPLOYEE_ID } from '../../config/demoUsers'
import { getErrorMessage } from '../../utils/errorMessage'

const router = useRouter()
const route = useRoute()
const categories = ref([])
const submitting = ref(false)
const feedback = ref(null)

const feedbackId = computed(() => route.query.feedbackId ? Number(route.query.feedbackId) : null)
const fromAi = computed(() => route.query.source === 'ai')

const form = reactive({
  title: '',
  description: '',
  categoryId: null,
  priority: 'MEDIUM',
})

async function loadCategories() {
  categories.value = await getCategories()
}

async function loadFeedback() {
  if (!feedbackId.value) {
    return
  }

  try {
    feedback.value = await getFeedbackById(feedbackId.value)
    form.title = feedback.value.question ? `AI 未解决：${feedback.value.question}` : ''
    form.description = buildDescriptionFromFeedback(feedback.value)
    form.categoryId = feedback.value.categoryId || null
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '反馈信息加载失败'))
  }
}

function buildDescriptionFromFeedback(data) {
  const lines = [
    `问题摘要：${data.question || ''}`,
  ]
  if (data.aiAnswer) {
    lines.push(`AI 回答摘要：${data.aiAnswer}`)
  }
  if (data.feedbackText) {
    lines.push(`补充说明：${data.feedbackText}`)
  }
  return lines.join('\n')
}

async function submitTicket() {
  if (!form.title || !form.description) {
    ElMessage.warning('请填写工单标题和问题描述')
    return
  }

  submitting.value = true
  try {
    await createTicket({
      title: form.title,
      description: form.description,
      categoryId: form.categoryId,
      priority: form.priority,
      requesterId: EMPLOYEE_ID,
      sourceAiFeedbackId: feedbackId.value,
    })
    ElMessage.success('工单提交成功')
    router.push('/employee/tickets')
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '工单提交失败，请确认演示用户和后端服务正常'))
  } finally {
    submitting.value = false
  }
}

onMounted(async () => {
  try {
    await loadCategories()
    await loadFeedback()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '页面数据加载失败'))
  }
})
</script>

<style scoped>
.ticket-form {
  max-width: 820px;
}
</style>
