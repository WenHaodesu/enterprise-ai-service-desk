import request from './request'

export function createTicket(data) {
  return request.post('/api/tickets', data)
}

export function getTickets() {
  return request.get('/api/tickets')
}

export function getTicketById(id) {
  return request.get(`/api/tickets/${id}`)
}

export function updateTicketStatus(id, data) {
  return request.put(`/api/tickets/${id}/status`, data)
}

export function addTicketComment(id, data) {
  return request.post(`/api/tickets/${id}/comments`, data)
}
