<template>
  <div class="page">
    <div class="page-header">
      <h1 class="page-title">企业数智服务台助手</h1>
      <p class="page-description">
        员工可以在这里咨询 IT 支持、账号权限、人事行政、报销审批和数据安全问题。
      </p>
    </div>

    <el-card shadow="never">
      <div class="ai-placeholder">
        <h2>MaxKB 问答窗口预留区域</h2>
        <p>后续可以在这里嵌入 MaxKB 知识库问答页面或接入自定义 AI 问答组件。</p>
      </div>
    </el-card>

    <el-alert
      title="如果 AI 回答无法解决问题，可以提交工单，由管理员继续处理。"
      type="info"
      show-icon
      :closable="false"
    />
  </div>
</template>

<style scoped>
.ai-placeholder {
  display: flex;
  min-height: 320px;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border: 1px dashed #cbd5e1;
  border-radius: 8px;
  background: #f8fafc;
  text-align: center;
}

.ai-placeholder h2 {
  margin: 0 0 12px;
  font-size: 20px;
  color: #111827;
}

.ai-placeholder p {
  margin: 0;
  color: #6b7280;
}
</style>
