<template>
  <div class="page">
    <div class="toolbar">
      <div class="page-header">
        <h1 class="page-title">知识沉淀候选</h1>
        <p class="page-description">
          查看从已解决工单中沉淀出来的候选知识。“已加入知识库”表示管理员已完成审核，后续可人工整理并更新至 MaxKB。
        </p>
      </div>
      <el-button @click="loadCandidates">刷新</el-button>
    </div>

    <el-card shadow="never">
      <el-table v-loading="loading" :data="candidates" empty-text="暂无知识候选">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="标题" min-width="160" />
        <el-table-column prop="questionSummary" label="问题摘要" min-width="220" show-overflow-tooltip />
        <el-table-column prop="answerSummary" label="处理方案" min-width="220" show-overflow-tooltip />
        <el-table-column label="来源工单" width="100">
          <template #default="{ row }">{{ row.ticketId || '-' }}</template>
        </el-table-column>
        <el-table-column label="创建人" width="120">
          <template #default="{ row }">{{ row.createdByName || '-' }}</template>
        </el-table-column>
        <el-table-column label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="statusTagType(row.status)">{{ candidateStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" width="180">
          <template #default="{ row }">{{ formatTime(row.createdAt) }}</template>
        </el-table-column>
        <el-table-column label="审核时间" width="180">
          <template #default="{ row }">{{ formatTime(row.reviewedAt) || '-' }}</template>
        </el-table-column>
        <el-table-column label="操作" width="220" fixed="right">
          <template #default="{ row }">
            <template v-if="row.status === 'PENDING'">
              <el-button link type="primary" @click="updateStatus(row, 'ADDED')">
                标记为已加入知识库
              </el-button>
              <el-button link type="danger" @click="updateStatus(row, 'REJECTED')">
                不采纳
              </el-button>
            </template>
            <span v-else class="muted-text">已审核</span>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getKnowledgeCandidates, updateKnowledgeCandidateStatus } from '../../api/knowledge'
import { ADMIN_ID } from '../../config/demoUsers'
import { getErrorMessage } from '../../utils/errorMessage'

const candidates = ref([])
const loading = ref(false)

function candidateStatusText(status) {
  return {
    PENDING: '待审核',
    ADDED: '已加入知识库',
    REJECTED: '不采纳',
  }[status] || status
}

function statusTagType(status) {
  return {
    PENDING: 'warning',
    ADDED: 'success',
    REJECTED: 'info',
  }[status] || ''
}

function formatTime(value) {
  return value ? value.replace('T', ' ').slice(0, 19) : ''
}

async function loadCandidates() {
  loading.value = true
  try {
    candidates.value = await getKnowledgeCandidates()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '知识候选加载失败'))
  } finally {
    loading.value = false
  }
}

async function updateStatus(row, status) {
  try {
    await updateKnowledgeCandidateStatus(row.id, {
      status,
      reviewedById: ADMIN_ID,
    })
    ElMessage.success(status === 'ADDED' ? '已标记为加入知识库' : '已标记为不采纳')
    await loadCandidates()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '知识候选状态更新失败'))
  }
}

onMounted(() => {
  loadCandidates()
})
</script>

<style scoped>
.muted-text {
  color: #9ca3af;
}
</style>
