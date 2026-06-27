package com.wenhao.aiservice.aiservicedesk.service;

import com.wenhao.aiservice.aiservicedesk.dto.DashboardSummaryResponse;
import com.wenhao.aiservice.aiservicedesk.enums.TicketStatus;
import com.wenhao.aiservice.aiservicedesk.repository.AiFeedbackRepository;
import com.wenhao.aiservice.aiservicedesk.repository.KnowledgeCandidateRepository;
import com.wenhao.aiservice.aiservicedesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TicketRepository ticketRepository;
    private final AiFeedbackRepository aiFeedbackRepository;
    private final KnowledgeCandidateRepository knowledgeCandidateRepository;

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getSummary() {
        return DashboardSummaryResponse.builder()
                .totalTickets(ticketRepository.count())
                .pendingTickets(ticketRepository.countByStatus(TicketStatus.PENDING))
                .processingTickets(ticketRepository.countByStatus(TicketStatus.PROCESSING))
                .resolvedTickets(ticketRepository.countByStatus(TicketStatus.RESOLVED))
                .closedTickets(ticketRepository.countByStatus(TicketStatus.CLOSED))
                .helpfulFeedbackCount(aiFeedbackRepository.countByHelpful(true))
                .unhelpfulFeedbackCount(aiFeedbackRepository.countByHelpful(false))
                .knowledgeCandidateCount(knowledgeCandidateRepository.count())
                .build();
    }
}
