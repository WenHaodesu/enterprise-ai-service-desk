package com.wenhao.aiservice.aiservicedesk.dto;

import com.wenhao.aiservice.aiservicedesk.entity.KnowledgeCandidate;
import com.wenhao.aiservice.aiservicedesk.enums.KnowledgeCandidateStatus;
import java.time.LocalDateTime;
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
public class KnowledgeCandidateResponse {

    private Long id;
    private Long ticketId;
    private String title;
    private String questionSummary;
    private String answerSummary;
    private KnowledgeCandidateStatus status;
    private Long createdById;
    private String createdByName;
    private Long reviewedById;
    private String reviewedByName;
    private LocalDateTime reviewedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static KnowledgeCandidateResponse from(KnowledgeCandidate candidate) {
        return KnowledgeCandidateResponse.builder()
                .id(candidate.getId())
                .ticketId(candidate.getTicket() == null ? null : candidate.getTicket().getId())
                .title(candidate.getTitle())
                .questionSummary(candidate.getQuestionSummary())
                .answerSummary(candidate.getAnswerSummary())
                .status(candidate.getStatus())
                .createdById(candidate.getCreatedBy().getId())
                .createdByName(candidate.getCreatedBy().getDisplayName())
                .reviewedById(candidate.getReviewedBy() == null ? null : candidate.getReviewedBy().getId())
                .reviewedByName(candidate.getReviewedBy() == null ? null : candidate.getReviewedBy().getDisplayName())
                .reviewedAt(candidate.getReviewedAt())
                .createdAt(candidate.getCreatedAt())
                .updatedAt(candidate.getUpdatedAt())
                .build();
    }
}
