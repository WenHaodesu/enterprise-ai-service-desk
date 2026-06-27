import { createRouter, createWebHistory } from 'vue-router'
import EmployeeLayout from '../layouts/EmployeeLayout.vue'
import AdminLayout from '../layouts/AdminLayout.vue'
import HomeView from '../views/HomeView.vue'
import EmployeeAiDeskView from '../views/employee/EmployeeAiDeskView.vue'
import EmployeeCreateTicketView from '../views/employee/EmployeeCreateTicketView.vue'
import EmployeeTicketListView from '../views/employee/EmployeeTicketListView.vue'
import EmployeeTicketDetailView from '../views/employee/EmployeeTicketDetailView.vue'
import AdminDashboardView from '../views/admin/AdminDashboardView.vue'
import AdminTicketListView from '../views/admin/AdminTicketListView.vue'
import AdminTicketDetailView from '../views/admin/AdminTicketDetailView.vue'
import AdminKnowledgeCandidateView from '../views/admin/AdminKnowledgeCandidateView.vue'
import AdminFeedbackView from '../views/admin/AdminFeedbackView.vue'

const routes = [
  {
    path: '/',
    component: HomeView,
  },
  {
    path: '/employee',
    component: EmployeeLayout,
    children: [
      {
        path: '',
        redirect: '/employee/ai-desk',
      },
      {
        path: 'ai-desk',
        component: EmployeeAiDeskView,
      },
      {
        path: 'tickets/create',
        component: EmployeeCreateTicketView,
      },
      {
        path: 'tickets',
        component: EmployeeTicketListView,
      },
      {
        path: 'tickets/:id',
        component: EmployeeTicketDetailView,
      },
    ],
  },
  {
    path: '/admin',
    component: AdminLayout,
    children: [
      {
        path: '',
        redirect: '/admin/dashboard',
      },
      {
        path: 'dashboard',
        component: AdminDashboardView,
      },
      {
        path: 'tickets',
        component: AdminTicketListView,
      },
      {
        path: 'tickets/:id',
        component: AdminTicketDetailView,
      },
      {
        path: 'knowledge-candidates',
        component: AdminKnowledgeCandidateView,
      },
      {
        path: 'feedback',
        component: AdminFeedbackView,
      },
    ],
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
