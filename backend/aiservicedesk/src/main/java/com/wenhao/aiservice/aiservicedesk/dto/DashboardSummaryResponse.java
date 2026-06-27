package com.wenhao.aiservice.aiservicedesk.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardSummaryResponse {

    private long totalTickets;
    private long pendingTickets;
    private long processingTickets;
    private long resolvedTickets;
    private long closedTickets;
    private long helpfulFeedbackCount;
    private long unhelpfulFeedbackCount;
    private long knowledgeCandidateCount;
}
