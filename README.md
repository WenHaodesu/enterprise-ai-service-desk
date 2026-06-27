# 企业内部 AI 服务台与知识库问答系统

这是一个面向企业内部服务场景的 AI 产品 Demo。项目通过 MaxKB 提供知识库问答入口，通过自研前后端实现 AI 反馈、工单流转、知识沉淀和数据看板。

核心流程：

```text
AI 自助问答 → AI 反馈 → 无帮助转工单 → 管理员处理 → 知识沉淀 → 数据复盘
```

项目主要用于产品助理 / AI 产品助理 / 数字化产品方向作品集展示，重点展示 AI 问答如何接入真实业务流程。

## 技术栈

前端：Vue 3、Vite、JavaScript、Element Plus、Axios

后端：Spring Boot 3.5.14、Java 17、Maven、Spring Data JPA、MySQL

AI 问答与测试：MaxKB、DeepSeek API、Apifox

## 核心功能

### AI 服务台

员工端嵌入 MaxKB 问答窗口，可咨询 IT 支持、账号权限、人事行政、报销审批、数据安全等问题。

### AI 反馈

员工可以对 AI 回答提交“有帮助”或“无帮助”反馈。无帮助反馈可以继续转成人工工单。

### 工单流转

员工提交工单后，管理员可以查看、处理、修改状态并添加处理记录。

工单状态：`PENDING` 待处理、`PROCESSING` 处理中、`RESOLVED` 已解决、`CLOSED` 已关闭。

### 知识沉淀

管理员可以将已解决或已关闭的典型工单生成知识沉淀候选，并审核为“已加入知识库”或“不采纳”。

### 数据看板

管理员可以查看工单总数、待处理数量、已解决数量、AI 有帮助反馈、无帮助反馈和知识沉淀候选数量。

## 项目启动

### 1. 创建 MySQL 数据库

```sql
CREATE DATABASE ai_service_desk
DEFAULT CHARACTER SET utf8mb4
DEFAULT COLLATE utf8mb4_unicode_ci;
```

### 2. 启动 MaxKB

MaxKB 本地默认访问：

```text
http://localhost:8080
```

当前前端嵌入的问答地址：

```text
http://localhost:8080/chat/eb913e2d34ed7862
```

### 3. 启动后端

```bash
cd backend/aiservicedesk
./mvnw spring-boot:run
```

Windows：

```bash
mvnw.cmd spring-boot:run
```

后端地址：`http://localhost:8081`

### 4. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端地址：`http://localhost:5173`

## 演示流程

1. 进入员工端 AI 服务台。
2. 使用 MaxKB 咨询企业内部问题。
3. 提交 AI 无帮助反馈，并转成人工工单。
4. 员工在“我的工单”中查看进度。
5. 管理员在工单管理中处理工单，并将工单改为已解决。
6. 管理员生成知识沉淀候选，并在知识沉淀页面审核。
7. 在数据看板和 AI 反馈页面查看结果变化。

## 当前限制

- MaxKB 使用 iframe 嵌入，前端无法自动读取 iframe 内部问答内容。
- AI 反馈中的问题摘要和回答摘要需要员工手动填写。
- 当前使用演示用户，不是真实登录系统。
- “已加入知识库”表示审核通过，不会自动同步到 MaxKB。
- 数据看板当前以数字卡片为主，暂未加入图表分析。
- 项目主要用于本地 Demo 和求职作品集展示。

## 后续优化

- 数据看板图表化。
- 工单列表增加筛选、搜索和分页。
- 增加真实登录和角色权限。
- 接入 MaxKB API，自动获取问答上下文。
- 审核通过的知识候选自动同步或半自动整理到知识库。
- 增加工单状态变更通知。

