<template>
  <el-container class="app-layout">
    <el-aside width="220px" class="app-aside admin-aside">
      <div class="brand">
        <div class="brand-title">管理后台</div>
        <div class="brand-subtitle">Admin Console</div>
      </div>

      <el-menu
        router
        :default-active="route.path"
        background-color="#111827"
        text-color="#d1d5db"
        active-text-color="#ffffff"
      >
        <el-menu-item index="/admin/dashboard">数据看板</el-menu-item>
        <el-menu-item index="/admin/tickets">工单管理</el-menu-item>
        <el-menu-item index="/admin/knowledge-candidates">知识沉淀</el-menu-item>
        <el-menu-item index="/admin/feedback">AI 反馈</el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="app-header">
        <span>管理员端 · 当前用户：管理员用户</span>
        <el-button link @click="router.push('/')">返回入口</el-button>
      </el-header>

      <el-main class="app-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
</script>
