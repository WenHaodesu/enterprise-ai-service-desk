package com.wenhao.aiservice.aiservicedesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateKnowledgeCandidateRequest {

    @NotNull
    private Long ticketId;

    @NotBlank
    private String title;

    @NotBlank
    private String questionSummary;

    @NotBlank
    private String answerSummary;

    @NotNull
    private Long createdById;
}
