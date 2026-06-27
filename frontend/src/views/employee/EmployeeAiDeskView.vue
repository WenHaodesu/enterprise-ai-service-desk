<template>
  <div class="page ai-desk-page">
    <div class="page-header">
      <h1 class="page-title">企业数智服务台助手</h1>
      <p class="page-description">
        员工可通过 AI 助手自助查询 IT 支持、账号权限、人事行政、报销审批、数据安全等问题。
      </p>
    </div>

    <div class="ai-workspace">
      <el-card class="chat-card" shadow="never">
        <div class="chat-header">
          <div>
            <h2>AI 自助问答</h2>
            <p>基于企业知识库提供即时问答服务。</p>
          </div>
        </div>

        <div class="iframe-wrap">
          <iframe
            class="maxkb-frame"
            src="http://localhost:8080/chat/eb913e2d34ed7862"
            frameborder="0"
            allow="microphone"
            title="MaxKB 企业知识库问答窗口"
          />
        </div>
      </el-card>

      <aside class="side-panel">
        <el-card class="info-card feedback-card" shadow="never">
          <h3>AI 是否解决了你的问题？</h3>
          <p>请根据本次问答效果提交反馈，用于后续知识库优化和服务复盘。</p>
          <div class="feedback-actions">
            <el-button type="success" plain @click="openFeedbackDialog(true)">有帮助</el-button>
            <el-button type="danger" plain @click="openFeedbackDialog(false)">无帮助</el-button>
          </div>
        </el-card>

        <el-card class="info-card" shadow="never">
          <h3>常见咨询范围</h3>
          <ul class="plain-list">
            <li>IT 支持</li>
            <li>账号权限</li>
            <li>人事行政</li>
            <li>报销审批</li>
            <li>数据安全</li>
          </ul>
        </el-card>

        <el-card class="info-card" shadow="never">
          <h3>使用建议</h3>
          <p>请先描述问题背景，再补充系统名称、报错信息、发生时间。</p>
        </el-card>

        <el-card class="info-card action-card" shadow="never">
          <h3>无法解决？</h3>
          <p>提交服务工单后，管理员会继续跟进并补充处理记录。</p>
          <el-button
            type="primary"
            class="support-button"
            @click="router.push('/employee/tickets/create')"
          >
            提交服务工单
          </el-button>
        </el-card>
      </aside>
    </div>

    <p class="notice">
      AI 回答仅作为自助查询参考，涉及账号权限、费用报销、数据安全等问题时，请以公司流程和管理员处理结果为准。
    </p>

    <el-dialog v-model="feedbackDialogVisible" :title="feedbackDialogTitle" width="560px">
      <template v-if="submittedUnhelpfulFeedbackId">
        <el-result
          icon="success"
          title="无帮助反馈已提交"
          sub-title="你可以继续将该反馈转为人工工单。"
        >
          <template #extra>
            <el-button type="primary" @click="goCreateTicketFromFeedback">
              转人工工单
            </el-button>
            <el-button @click="closeFeedbackDialog">稍后处理</el-button>
          </template>
        </el-result>
      </template>

      <el-form v-else :model="feedbackForm" label-width="110px">
        <el-form-item label="问题摘要" required>
          <el-input
            v-model="feedbackForm.question"
            type="textarea"
            :rows="3"
            placeholder="请简要描述你刚才咨询的问题"
          />
        </el-form-item>
        <el-form-item label="AI 回答摘要">
          <el-input
            v-model="feedbackForm.aiAnswer"
            type="textarea"
            :rows="3"
            placeholder="可选：简要记录 AI 给出的回答"
          />
        </el-form-item>
        <el-form-item label="问题分类">
          <el-select v-model="feedbackForm.categoryId" placeholder="请选择分类" clearable>
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="补充说明">
          <el-input
            v-model="feedbackForm.feedbackText"
            type="textarea"
            :rows="2"
            placeholder="可选：补充说明 AI 回答效果"
          />
        </el-form-item>
      </el-form>

      <template v-if="!submittedUnhelpfulFeedbackId" #footer>
        <el-button @click="closeFeedbackDialog">取消</el-button>
        <el-button type="primary" :loading="feedbackSubmitting" @click="submitFeedback">
          提交反馈
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getCategories } from '../../api/category'
import { createFeedback } from '../../api/feedback'
import { EMPLOYEE_ID } from '../../config/demoUsers'
import { getErrorMessage } from '../../utils/errorMessage'

const router = useRouter()
const categories = ref([])
const feedbackDialogVisible = ref(false)
const feedbackSubmitting = ref(false)
const currentHelpful = ref(true)
const submittedUnhelpfulFeedbackId = ref(null)

const feedbackForm = reactive({
  question: '',
  aiAnswer: '',
  categoryId: null,
  feedbackText: '',
})

const feedbackDialogTitle = computed(() =>
  currentHelpful.value ? '提交有帮助反馈' : '提交无帮助反馈',
)

function resetFeedbackForm() {
  feedbackForm.question = ''
  feedbackForm.aiAnswer = ''
  feedbackForm.categoryId = null
  feedbackForm.feedbackText = ''
  submittedUnhelpfulFeedbackId.value = null
}

function openFeedbackDialog(helpful) {
  currentHelpful.value = helpful
  resetFeedbackForm()
  feedbackDialogVisible.value = true
}

function closeFeedbackDialog() {
  feedbackDialogVisible.value = false
}

async function submitFeedback() {
  if (!feedbackForm.question) {
    ElMessage.warning('请填写问题摘要')
    return
  }

  feedbackSubmitting.value = true
  try {
    const feedback = await createFeedback({
      userId: EMPLOYEE_ID,
      question: feedbackForm.question,
      aiAnswer: feedbackForm.aiAnswer,
      helpful: currentHelpful.value,
      categoryId: feedbackForm.categoryId,
      feedbackText: feedbackForm.feedbackText,
    })

    if (currentHelpful.value) {
      ElMessage.success('反馈已提交，感谢你的评价。')
      closeFeedbackDialog()
    } else {
      submittedUnhelpfulFeedbackId.value = feedback.id
      ElMessage.success('反馈已提交，可继续转人工工单。')
    }
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '反馈提交失败，请确认后端服务正常'))
  } finally {
    feedbackSubmitting.value = false
  }
}

function goCreateTicketFromFeedback() {
  router.push(`/employee/tickets/create?source=ai&feedbackId=${submittedUnhelpfulFeedbackId.value}`)
}

async function loadCategories() {
  try {
    categories.value = await getCategories()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '问题分类加载失败'))
  }
}

onMounted(() => {
  loadCategories()
})
</script>

<style scoped>
.ai-desk-page {
  gap: 18px;
}

.ai-workspace {
  display: grid;
  grid-template-columns: minmax(0, 3fr) minmax(280px, 1fr);
  gap: 20px;
  align-items: start;
}

.chat-card {
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 10px 28px rgba(15, 23, 42, 0.06);
}

.chat-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 16px;
}

.chat-header h2 {
  margin: 0;
  font-size: 18px;
  color: #111827;
}

.chat-header p {
  margin: 6px 0 0;
  color: #6b7280;
  font-size: 14px;
}

.iframe-wrap {
  height: 720px;
  overflow: hidden;
  border: 1px solid #dbe3ef;
  border-radius: 8px;
  background: #ffffff;
}

.maxkb-frame {
  display: block;
  width: 100%;
  height: 100%;
}

.side-panel {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.info-card {
  border: 1px solid #e5e7eb;
  border-radius: 8px;
}

.info-card h3 {
  margin: 0 0 10px;
  color: #111827;
  font-size: 16px;
}

.info-card p {
  margin: 0;
  color: #6b7280;
  line-height: 1.7;
}

.feedback-card {
  border-color: #d7e3f4;
}

.feedback-actions {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
  margin-top: 18px;
}

.plain-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin: 0;
  padding: 0;
  list-style: none;
}

.plain-list li {
  padding: 6px 10px;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #f8fafc;
  color: #374151;
  font-size: 13px;
}

.action-card {
  border-color: #d7e3f4;
}

.support-button {
  width: 100%;
  margin-top: 18px;
}

.notice {
  margin: 0;
  padding: 0 2px;
  color: #6b7280;
  font-size: 13px;
  line-height: 1.6;
}

@media (max-width: 1080px) {
  .ai-workspace {
    grid-template-columns: 1fr;
  }

  .iframe-wrap {
    height: 720px;
  }
}
</style>
