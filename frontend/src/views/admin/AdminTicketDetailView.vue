<template>
  <div class="page">
    <div class="toolbar">
      <div class="page-header">
        <h1 class="page-title">工单详情处理</h1>
        <p class="page-description">查看完整工单信息，修改状态并添加处理记录。</p>
      </div>
      <el-button @click="router.push('/admin/tickets')">返回工单列表</el-button>
    </div>

    <el-card v-loading="loading" shadow="never">
      <template v-if="ticket">
        <div class="detail-grid">
          <div class="detail-item">
            <span class="detail-label">工单标题</span>
            <span class="detail-value">{{ ticket.title }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">提交人</span>
            <span class="detail-value">{{ ticket.requesterName || '-' }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">分类</span>
            <span class="detail-value">{{ ticket.categoryName || '-' }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">优先级</span>
            <span class="detail-value">{{ priorityText(ticket.priority) }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">状态</span>
            <span class="detail-value">{{ statusText(ticket.status) }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">处理人</span>
            <span class="detail-value">{{ ticket.assigneeName || '-' }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">来源 AI 反馈</span>
            <span class="detail-value">{{ ticket.sourceAiFeedbackId || '-' }}</span>
          </div>
          <div class="detail-item">
            <span class="detail-label">解决时间</span>
            <span class="detail-value">{{ formatTime(ticket.resolvedAt) || '-' }}</span>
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
      <template #header>状态处理</template>
      <el-form inline>
        <el-form-item label="工单状态">
          <el-select v-model="statusForm.status" style="width: 180px">
            <el-option label="待处理" value="PENDING" />
            <el-option label="处理中" value="PROCESSING" />
            <el-option label="已解决" value="RESOLVED" />
            <el-option label="已关闭" value="CLOSED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="statusSubmitting" @click="submitStatus">
            保存状态
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never">
      <template #header>
        <div class="toolbar">
          <span>知识沉淀</span>
          <el-tag v-if="existingCandidate" type="success">已生成候选</el-tag>
        </div>
      </template>
      <p class="card-text">已解决或已关闭的工单可以沉淀为候选知识，后续由管理员审核并人工整理至 MaxKB。</p>
      <el-button
        v-if="canCreateCandidate"
        type="primary"
        plain
        @click="openCandidateDialog"
      >
        生成知识沉淀候选
      </el-button>
      <el-alert
        v-else-if="ticket && !isResolvedOrClosed"
        title="工单解决或关闭后才能生成知识沉淀候选。"
        type="info"
        show-icon
        :closable="false"
      />
    </el-card>

    <el-card shadow="never">
      <template #header>添加处理记录</template>
      <el-form :model="commentForm" label-width="90px">
        <el-form-item label="处理内容">
          <el-input
            v-model="commentForm.content"
            type="textarea"
            :rows="4"
            placeholder="请输入处理说明、解决方案或沟通记录"
          />
        </el-form-item>
        <el-form-item label="内部备注">
          <el-switch v-model="commentForm.internal" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="commentSubmitting" @click="submitComment">
            添加记录
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never">
      <template #header>处理记录</template>
      <el-timeline v-if="comments.length > 0">
        <el-timeline-item
          v-for="comment in comments"
          :key="comment.id"
          :timestamp="formatTime(comment.createdAt)"
        >
          <strong>{{ comment.authorName || '未知用户' }}</strong>
          <el-tag v-if="comment.internal" size="small" class="comment-tag">内部备注</el-tag>
          <p>{{ comment.content }}</p>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-else description="暂无处理记录" />
    </el-card>

    <el-dialog v-model="candidateDialogVisible" title="生成知识沉淀候选" width="620px">
      <el-form :model="candidateForm" label-width="110px">
        <el-form-item label="候选标题" required>
          <el-input v-model="candidateForm.title" />
        </el-form-item>
        <el-form-item label="问题摘要" required>
          <el-input v-model="candidateForm.questionSummary" type="textarea" :rows="4" />
        </el-form-item>
        <el-form-item label="处理方案" required>
          <el-input
            v-model="candidateForm.answerSummary"
            type="textarea"
            :rows="4"
            placeholder="请整理管理员处理记录中的解决方案"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="candidateDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="candidateSubmitting" @click="submitCandidate">
          生成候选
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { addTicketComment, getTicketById, updateTicketStatus } from '../../api/ticket'
import { createKnowledgeCandidate, getKnowledgeCandidates } from '../../api/knowledge'
import { ADMIN_ID } from '../../config/demoUsers'
import { getErrorMessage } from '../../utils/errorMessage'

const route = useRoute()
const router = useRouter()
const ticket = ref(null)
const comments = ref([])
const existingCandidate = ref(null)
const loading = ref(false)
const statusSubmitting = ref(false)
const commentSubmitting = ref(false)
const candidateDialogVisible = ref(false)
const candidateSubmitting = ref(false)

const statusForm = reactive({
  status: 'PENDING',
})

const commentForm = reactive({
  content: '',
  internal: false,
})

const candidateForm = reactive({
  title: '',
  questionSummary: '',
  answerSummary: '',
})

const isResolvedOrClosed = computed(() =>
  ticket.value?.status === 'RESOLVED' || ticket.value?.status === 'CLOSED',
)

const canCreateCandidate = computed(() =>
  ticket.value && isResolvedOrClosed.value && !existingCandidate.value,
)

function normalizeDetail(data) {
  ticket.value = data.ticket || data
  comments.value = data.comments || data.ticketComments || []
  statusForm.status = ticket.value?.status || 'PENDING'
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

async function loadExistingCandidate() {
  const candidates = await getKnowledgeCandidates()
  existingCandidate.value = candidates.find((candidate) => String(candidate.ticketId) === String(route.params.id)) || null
}

async function loadDetail() {
  loading.value = true
  try {
    normalizeDetail(await getTicketById(route.params.id))
    await loadExistingCandidate()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '工单详情加载失败'))
  } finally {
    loading.value = false
  }
}

async function submitStatus() {
  statusSubmitting.value = true
  try {
    await updateTicketStatus(route.params.id, {
      status: statusForm.status,
      assigneeId: ADMIN_ID,
    })
    ElMessage.success('工单状态已更新')
    await loadDetail()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '状态更新失败'))
  } finally {
    statusSubmitting.value = false
  }
}

async function submitComment() {
  if (!commentForm.content) {
    ElMessage.warning('请输入处理内容')
    return
  }

  commentSubmitting.value = true
  try {
    await addTicketComment(route.params.id, {
      authorId: ADMIN_ID,
      content: commentForm.content,
      internal: commentForm.internal,
    })
    ElMessage.success('处理记录已添加')
    commentForm.content = ''
    commentForm.internal = false
    await loadDetail()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '添加处理记录失败'))
  } finally {
    commentSubmitting.value = false
  }
}

function openCandidateDialog() {
  candidateForm.title = ticket.value?.title || ''
  candidateForm.questionSummary = ticket.value?.description || ''
  candidateForm.answerSummary = comments.value
    .filter((comment) => !comment.internal)
    .map((comment) => comment.content)
    .join('\n')
  candidateDialogVisible.value = true
}

async function submitCandidate() {
  if (!candidateForm.title || !candidateForm.questionSummary || !candidateForm.answerSummary) {
    ElMessage.warning('请填写候选标题、问题摘要和处理方案')
    return
  }

  candidateSubmitting.value = true
  try {
    await createKnowledgeCandidate({
      ticketId: Number(route.params.id),
      title: candidateForm.title,
      questionSummary: candidateForm.questionSummary,
      answerSummary: candidateForm.answerSummary,
      createdById: ADMIN_ID,
    })
    ElMessage.success('已生成知识沉淀候选')
    candidateDialogVisible.value = false
    await loadDetail()
  } catch (error) {
    ElMessage.error(getErrorMessage(error, '生成知识沉淀候选失败'))
  } finally {
    candidateSubmitting.value = false
  }
}

onMounted(() => {
  loadDetail()
})
</script>

<style scoped>
.comment-tag {
  margin-left: 8px;
}

.card-text {
  margin: 0 0 14px;
  color: #6b7280;
  line-height: 1.7;
}
</style>
