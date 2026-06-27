<template>
  <el-container class="app-layout">
    <el-aside width="220px" class="app-aside employee-aside">
      <div class="brand">
        <div class="brand-title">员工服务台</div>
        <div class="brand-subtitle">Employee Portal</div>
      </div>

      <el-menu
        router
        :default-active="route.path"
        background-color="#0f172a"
        text-color="#cbd5e1"
        active-text-color="#ffffff"
      >
        <el-menu-item index="/employee/ai-desk">AI 服务台</el-menu-item>
        <el-menu-item index="/employee/tickets/create">提交工单</el-menu-item>
        <el-menu-item index="/employee/tickets">我的工单</el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="app-header">
        <span>员工端 · 当前用户：员工用户</span>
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
