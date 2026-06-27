<template>
  <el-container class="main-layout">
    <el-aside width="220px" class="layout-aside">
      <div class="brand">
        <div class="brand-title">企业 AI 服务台</div>
        <div class="brand-subtitle">Service Desk</div>
      </div>

      <el-menu
        router
        :default-active="route.path"
        background-color="#111827"
        text-color="#d1d5db"
        active-text-color="#ffffff"
      >
        <el-menu-item index="/dashboard">数据看板</el-menu-item>
        <el-menu-item index="/ai-desk">AI 服务台</el-menu-item>
        <el-menu-item index="/tickets">工单管理</el-menu-item>
        <el-menu-item index="/tickets/create">创建工单</el-menu-item>
        <el-menu-item index="/knowledge-candidates">知识沉淀</el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="layout-header">
        <span>企业内部 AI 服务台与知识库问答系统</span>
      </el-header>

      <el-main class="layout-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute } from 'vue-router'

const route = useRoute()
</script>

<style scoped>
.main-layout {
  min-height: 100vh;
}

.layout-aside {
  background: #111827;
  color: #ffffff;
}

.brand {
  height: 76px;
  padding: 18px 20px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}

.brand-title {
  font-size: 17px;
  font-weight: 700;
}

.brand-subtitle {
  margin-top: 4px;
  font-size: 12px;
  color: #9ca3af;
}

.layout-header {
  display: flex;
  align-items: center;
  padding: 0 24px;
  background: #ffffff;
  border-bottom: 1px solid #e5e7eb;
  font-weight: 600;
  color: #111827;
}

.layout-main {
  padding: 24px;
  background: #f5f7fb;
}

:deep(.el-menu) {
  border-right: none;
}
</style>
