<template>
  <div class="home-page">
    <el-card class="home-card" shadow="never">
      <h1>企业内部 AI 服务台与知识库问答系统</h1>
      <p>面向企业员工的 AI 自助问答、服务工单、人工处理和知识沉淀平台。</p>

      <div class="home-actions">
        <el-button type="primary" size="large" @click="router.push('/employee/ai-desk')">
          进入员工端
        </el-button>
        <el-button size="large" @click="router.push('/admin/dashboard')">
          进入管理员端
        </el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()
</script>

<style scoped>
.home-page {
  display: flex;
  min-height: 100vh;
  align-items: center;
  justify-content: center;
  padding: 24px;
  background: #f5f7fb;
}

.home-card {
  width: min(720px, 100%);
  padding: 20px;
  text-align: center;
}

.home-card h1 {
  margin: 0 0 16px;
  font-size: 30px;
  color: #111827;
}

.home-card p {
  margin: 0;
  color: #6b7280;
  line-height: 1.8;
}

.home-actions {
  display: flex;
  justify-content: center;
  gap: 14px;
  margin-top: 28px;
}
</style>
