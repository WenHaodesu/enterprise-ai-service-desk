<template>
  <div class="page">
    <div class="toolbar">
      <div class="page-header">
        <h1 class="page-title">工单详情</h1>
        <p class="page-description">员工端仅查看工单信息和管理员处理记录。</p>
      </div>
      <el-button @click="router.push('/employee/tickets')">返回我的工单</el-button>
    </div>

    <el-card v-loading="loading" shadow="never">
      <template v-if="ticket">
        <div class="detail-grid">
          <div class="detail-item">
            <span class="detail-label">工单标题</span>
            <span class="detail-value">{{ ticket.title }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">状态</span>
            <span class="detail-value">{{ statusText(ticket.status) }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">分类</span>
            <span class="detail-value">{{ getCategoryName(ticket) }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">优先级</span>
            <span class="detail-value">{{ priorityText(ticket.priority) }}</span>
          </div>
          <div class="detail-item full-row">
            <span class="detail-label">问题描述</span>
            <span class="detail-value">{{ ticket.description }}</span>
          </div>
        </div>
      </template>
      <el-empty v-else description="未找到工单" />
    </el-card>

    <el-card shadow="never">
      <template #header>处理记录</template>
      <el-timeline v-if="comments.length > 0">
        <el-timeline-item
          v-for="comment in comments"
          :key="comment.id"
          :timestamp="formatTime(comment.createdAt)"
        >
          <strong>{{ comment.authorName || comment.author?.displayName || '未知用户' }}</strong>
          <p>{{ comment.content }}</p>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-else description="暂无处理记录" />
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getTicketById } from '../../api/ticket'

const route = useRoute()
const router = useRouter()
const ticket = ref(null)
const comments = ref([])
const loading = ref(false)

function normalizeDetail(data) {
  ticket.value = data.ticket || data
  comments.value = data.comments || data.ticketComments || []
}

function getCategoryName(data) {
  return data.categoryName || data.category?.name || '-'
}

function statusText(status) {
  return {
    PENDING: '待处理',
    PROCESSING: '处理中',
    RESOLVED: '已解决',
    CLOSED: '已关闭',
  }[status] || status
}

function priorityText(priority) {
  return {
    LOW: '低',
    MEDIUM: '中',
    HIGH: '高',
    URGENT: '紧急',
  }[priority] || priority
}

function formatTime(value) {
  return value ? value.replace('T', ' ').slice(0, 19) : ''
}

async function loadDetail() {
  loading.value = true
  try {
    normalizeDetail(await getTicketById(route.params.id))
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadDetail()
})
</script>
