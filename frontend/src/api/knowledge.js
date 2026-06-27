import request from './request'

export function createKnowledgeCandidate(data) {
  return request.post('/api/knowledge-candidates', data)
}

export function getKnowledgeCandidates() {
  return request.get('/api/knowledge-candidates')
}

export function updateKnowledgeCandidateStatus(id, data) {
  return request.put(`/api/knowledge-candidates/${id}/status`, data)
}
