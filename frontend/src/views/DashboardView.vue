<template>
  <div class="page">
    <div class="page-header">
      <h1 class="page-title">企业 AI 服务台数据看板</h1>
      <p class="page-description">用于展示工单、AI 反馈和知识沉淀的运营数据。</p>
    </div>

    <el-card shadow="never">
      <template #header>
        <div class="card-header">
          <span>问题分类连接测试</span>
          <el-button size="small" @click="loadCategories">刷新</el-button>
        </div>
      </template>

      <el-alert
        v-if="errorMessage"
        type="error"
        :title="errorMessage"
        show-icon
        :closable="false"
        class="status-alert"
      />

      <el-skeleton v-if="loading" :rows="4" animated />

      <el-empty v-else-if="categories.length === 0 && !errorMessage" description="暂无分类数据" />

      <el-row v-else :gutter="16">
        <el-col
          v-for="category in categories"
          :key="category.id"
          :xs="24"
          :sm="12"
          :lg="8"
        >
          <el-card class="category-card" shadow="hover">
            <h3>{{ category.name }}</h3>
            <p>{{ category.description || '暂无分类说明' }}</p>
          </el-card>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { getCategories } from '../api/category'

const categories = ref([])
const loading = ref(false)
const errorMessage = ref('')

async function loadCategories() {
  loading.value = true
  errorMessage.value = ''
  try {
    categories.value = await getCategories()
  } catch (error) {
    errorMessage.value = '分类接口连接失败，请确认后端服务已在 8081 端口启动。'
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadCategories()
})
</script>

<style scoped>
.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-weight: 600;
}

.status-alert {
  margin-bottom: 16px;
}

.category-card {
  min-height: 126px;
  margin-bottom: 16px;
}

.category-card h3 {
  margin: 0 0 10px;
  font-size: 18px;
  color: #111827;
}

.category-card p {
  margin: 0;
  color: #6b7280;
  line-height: 1.6;
}
</style>
