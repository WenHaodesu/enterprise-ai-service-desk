<template>
  <div class="page">
    <div class="page-header">
      <h1 class="page-title">管理员数据看板</h1>
      <p class="page-description">查看工单、AI 反馈和知识沉淀的核心运营数据。</p>
    </div>

    <el-row :gutter="16">
      <el-col v-for="item in summaryCards" :key="item.label" :xs="24" :sm="12" :lg="6">
        <el-card class="summary-card" shadow="never">
          <div class="summary-label">{{ item.label }}</div>
          <div class="summary-value">{{ item.value }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-card shadow="never">
      <template #header>
        <div class="toolbar">
          <span>问题分类连接测试</span>
          <el-button size="small" @click="loadData">刷新</el-button>
        </div>
      </template>

      <el-row :gutter="16">
        <el-col v-for="category in categories" :key="category.id" :xs="24" :sm="12" :lg="8">
          <el-card class="category-card" shadow="hover">
            <h3>{{ category.name }}</h3>
            <p>{{ category.description || '暂无分类说明' }}</p>
          </el-card>
        </el-col>
      </el-row>
      <el-empty v-if="categories.length === 0" description="暂无分类数据" />
    </el-card>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { getCategories } from '../../api/category'
import { getDashboardSummary } from '../../api/dashboard'

const summary = ref({})
const categories = ref([])

const summaryCards = computed(() => [
  { label: '工单总数', value: summary.value.totalTickets || 0 },
  { label: '待处理', value: summary.value.pendingTickets || 0 },
  { label: '处理中', value: summary.value.processingTickets || 0 },
  { label: '已解决', value: summary.value.resolvedTickets || 0 },
  { label: '已关闭', value: summary.value.closedTickets || 0 },
  { label: '有帮助反馈', value: summary.value.helpfulFeedbackCount || 0 },
  { label: '无帮助反馈', value: summary.value.unhelpfulFeedbackCount || 0 },
  { label: '知识沉淀候选数', value: summary.value.knowledgeCandidateCount || 0 },
])

async function loadData() {
  const [summaryData, categoryData] = await Promise.all([
    getDashboardSummary(),
    getCategories(),
  ])
  summary.value = summaryData
  categories.value = categoryData
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.summary-card {
  margin-bottom: 16px;
}

.summary-label {
  color: #6b7280;
  font-size: 14px;
}

.summary-value {
  margin-top: 8px;
  font-size: 28px;
  font-weight: 700;
  color: #111827;
}

.category-card {
  min-height: 126px;
  margin-bottom: 16px;
}

.category-card h3 {
  margin: 0 0 10px;
  font-size: 18px;
}

.category-card p {
  margin: 0;
  color: #6b7280;
  line-height: 1.6;
}
</style>
