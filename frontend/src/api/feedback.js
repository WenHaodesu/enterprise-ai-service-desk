import request from './request'

export function createFeedback(data) {
  return request.post('/api/feedback', data)
}

export function getFeedbackList() {
  return request.get('/api/feedback')
}

export function getFeedbackById(id) {
  return request.get(`/api/feedback/${id}`)
}
