<template>
  <div class="page">
    <div class="toolbar">
      <div class="page-header">
        <h1 class="page-title">我的工单</h1>
        <p class="page-description">查看当前员工提交过的服务工单。</p>
      </div>
      <el-button type="primary" @click="router.push('/employee/tickets/create')">
        提交工单
      </el-button>
    </div>

    <el-card shadow="never">
      <el-table v-loading="loading" :data="myTickets" empty-text="暂无工单">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="标题" min-width="180" />
        <el-table-column label="分类" width="140">
          <template #default="{ row }">{{ getCategoryName(row) }}</template>
        </el-table-column>
        <el-table-column label="优先级" width="100">
          <template #default="{ row }">{{ priorityText(row.priority) }}</template>
        </el-table-column>
        <el-table-column label="状态" width="110">
          <template #default="{ row }">
            <el-tag>{{ statusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" width="180">
          <template #default="{ row }">{{ formatTime(row.createdAt) }}</template>
        </el-table-column>
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" @click="router.push(`/employee/tickets/${row.id}`)">
              查看详情
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { getTickets } from '../../api/ticket'
import { EMPLOYEE_ID } from '../../config/demoUsers'

const router = useRouter()
const tickets = ref([])
const loading = ref(false)

const myTickets = computed(() =>
  tickets.value.filter((ticket) => getRequesterId(ticket) === EMPLOYEE_ID),
)

function getRequesterId(ticket) {
  return ticket.requesterId || ticket.requester?.id
}

function getCategoryName(ticket) {
  return ticket.categoryName || ticket.category?.name || '-'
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
  return value ? value.replace('T', ' ').slice(0, 19) : '-'
}

async function loadTickets() {
  loading.value = true
  try {
    tickets.value = await getTickets()
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadTickets()
})
</script>
