package com.wenhao.aiservice.aiservicedesk.service;

import com.wenhao.aiservice.aiservicedesk.dto.CreateKnowledgeCandidateRequest;
import com.wenhao.aiservice.aiservicedesk.dto.KnowledgeCandidateResponse;
import com.wenhao.aiservice.aiservicedesk.dto.UpdateKnowledgeCandidateStatusRequest;
import com.wenhao.aiservice.aiservicedesk.entity.KnowledgeCandidate;
import com.wenhao.aiservice.aiservicedesk.entity.Ticket;
import com.wenhao.aiservice.aiservicedesk.entity.User;
import com.wenhao.aiservice.aiservicedesk.enums.KnowledgeCandidateStatus;
import com.wenhao.aiservice.aiservicedesk.enums.TicketStatus;
import com.wenhao.aiservice.aiservicedesk.repository.KnowledgeCandidateRepository;
import com.wenhao.aiservice.aiservicedesk.repository.TicketRepository;
import com.wenhao.aiservice.aiservicedesk.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KnowledgeCandidateService {

    private final KnowledgeCandidateRepository knowledgeCandidateRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    @Transactional
    public KnowledgeCandidateResponse createCandidate(CreateKnowledgeCandidateRequest request) {
        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new IllegalArgumentException("工单不存在"));
        if (ticket.getStatus() != TicketStatus.RESOLVED && ticket.getStatus() != TicketStatus.CLOSED) {
            throw new IllegalArgumentException("只有已解决或已关闭的工单可以沉淀为知识候选");
        }
        if (knowledgeCandidateRepository.existsByTicketId(ticket.getId())) {
            throw new IllegalArgumentException("该工单已经创建过知识候选");
        }

        User createdBy = userRepository.findById(request.getCreatedById())
                .orElseThrow(() -> new IllegalArgumentException("创建人不存在"));

        KnowledgeCandidate candidate = KnowledgeCandidate.builder()
                .ticket(ticket)
                .title(request.getTitle())
                .questionSummary(request.getQuestionSummary())
                .answerSummary(request.getAnswerSummary())
                .status(KnowledgeCandidateStatus.PENDING)
                .createdBy(createdBy)
                .build();

        return KnowledgeCandidateResponse.from(knowledgeCandidateRepository.save(candidate));
    }

    @Transactional(readOnly = true)
    public List<KnowledgeCandidateResponse> getAllCandidates() {
        return knowledgeCandidateRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(KnowledgeCandidateResponse::from)
                .toList();
    }

    @Transactional
    public KnowledgeCandidateResponse updateStatus(Long id, UpdateKnowledgeCandidateStatusRequest request) {
        KnowledgeCandidate candidate = knowledgeCandidateRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("知识候选不存在"));
        if (candidate.getStatus() != KnowledgeCandidateStatus.PENDING) {
            throw new IllegalArgumentException("该知识候选已审核，不能重复操作");
        }

        candidate.setStatus(request.getStatus());
        if (request.getReviewedById() != null) {
            User reviewedBy = userRepository.findById(request.getReviewedById())
                    .orElseThrow(() -> new IllegalArgumentException("审核人不存在"));
            candidate.setReviewedBy(reviewedBy);
        }

        if (request.getStatus() == KnowledgeCandidateStatus.ADDED
                || request.getStatus() == KnowledgeCandidateStatus.REJECTED) {
            candidate.setReviewedAt(LocalDateTime.now());
        }

        return KnowledgeCandidateResponse.from(knowledgeCandidateRepository.save(candidate));
    }
}
