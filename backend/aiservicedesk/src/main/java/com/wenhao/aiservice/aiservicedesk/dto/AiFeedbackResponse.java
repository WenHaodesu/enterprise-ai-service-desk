package com.wenhao.aiservice.aiservicedesk.dto;

import com.wenhao.aiservice.aiservicedesk.entity.AiFeedback;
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
public class AiFeedbackResponse {

    private Long id;
    private Long userId;
    private String userName;
    private Long categoryId;
    private String categoryName;
    private String question;
    private String aiAnswer;
    private Boolean helpful;
    private String feedbackText;
    private Boolean convertedToTicket;
    private Long createdTicketId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static AiFeedbackResponse from(AiFeedback feedback) {
        return AiFeedbackResponse.builder()
                .id(feedback.getId())
                .userId(feedback.getUser().getId())
                .userName(feedback.getUser().getDisplayName())
                .categoryId(feedback.getCategory() == null ? null : feedback.getCategory().getId())
                .categoryName(feedback.getCategory() == null ? null : feedback.getCategory().getName())
                .question(feedback.getQuestion())
                .aiAnswer(feedback.getAiAnswer())
                .helpful(feedback.getHelpful())
                .feedbackText(feedback.getFeedbackText())
                .convertedToTicket(feedback.getConvertedToTicket())
                .createdTicketId(feedback.getCreatedTicket() == null ? null : feedback.getCreatedTicket().getId())
                .createdAt(feedback.getCreatedAt())
                .updatedAt(feedback.getUpdatedAt())
                .build();
    }
}
