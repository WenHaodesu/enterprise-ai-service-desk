<template>
  <div class="page">
    <div class="toolbar">
      <div class="page-header">
        <h1 class="page-title">AI 反馈列表</h1>
        <p class="page-description">查看员工对 AI 回答的有帮助、无帮助和转人工情况。</p>
      </div>
      <el-button @click="loadFeedback">刷新</el-button>
    </div>

    <el-card shadow="never">
      <div class="filter-bar">
        <el-radio-group v-model="filterType">
          <el-radio-button label="ALL">全部</el-radio-button>
          <el-radio-button label="HELPFUL">有帮助</el-radio-button>
          <el-radio-button label="UNHELPFUL">无帮助</el-radio-button>
          <el-radio-button label="CONVERTED">已转工单</el-radio-button>
          <el-radio-button label="NOT_CONVERTED">未转工单</el-radio-button>
        </el-radio-group>
      </div>

      <el-table v-loading="loading" :data="filteredFeedbackList" empty-text="暂无反馈">
        <el-table-column prop="question" label="问题摘要" min-width="220" show-overflow-tooltip />
        <el-table-column prop="aiAnswer" label="AI 回答摘要" min-width="220" show-overflow-tooltip />
        <el-table-column label="是否有帮助" width="120">
          <template #default="{ row }">
            <el-tag :type="row.helpful ? 'success' : 'danger'">
              {{ row.helpful ? '有帮助' : '无帮助' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="问题分类" width="130">
          <template #default="{ row }">{{ row.categoryName || row.category?.name || '-' }}</template>
        </el-table-column>
        <el-table-column prop="feedbackText" label="补充说明" min-width="180" show-overflow-tooltip />
        <el-table-column label="转工单状态" width="120">
          <template #default="{ row }">
            <el-tag :type="row.convertedToTicket ? 'success' : 'info'">
              {{ row.convertedToTicket ? '已转工单' : '未转工单' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="关联工单" width="100">
          <template #default="{ row }">
            <el-button
              v-if="row.createdTicketId"
              link
              type="primary"
              @click="router.push(`/admin/tickets/${row.createdTicketId}`)"
            >
              #{{ row.createdTicketId }}
            </el-button>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="提交时间" width="180">
          <template #default="{ row }">{{ formatTime(row.createdAt) }}</template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getFeedbackList } from '../../api/feedback'
import { getErrorMessage } from '../../utils/errorMessage'

const router = useRouter()
const feedbackList = ref([])
const loading = ref(false)
const filterType = ref('ALL')

const filteredFeedbackList = computed(() => {
  if (filterType.value === 'HELPFUL') {
    return feedbackList.value.filter((item) => item.helpful === true)
  }
  if (filterType.value === 'UNHELPFUL') {
    return feedbackList.value.filter((item) => item.helpful === false)
  }
  if (filterType.value === 'CONVERTED') {
    return feedbackList.value.filter((item) => item.convertedToTicket === true)
  }
  if (filterType.value === 'NOT_CONVERTED') {
    return feedbackList.value.filter((item) => item.convertedToTicket === false)
  }
  return feedbackList.value
})

function formatTime(value) {
  return value ? value.replace('T', ' ').slice(0, 19) : '-'
}

async function loadFeedback() {
  loading.value = true
  try {
    feedbackList.value = await getFeedbackList()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, 'AI 反馈加载失败'))
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadFeedback()
})
</script>

<style scoped>
.filter-bar {
  margin-bottom: 16px;
}
</style>
