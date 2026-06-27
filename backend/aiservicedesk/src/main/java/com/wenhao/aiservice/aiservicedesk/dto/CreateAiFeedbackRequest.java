package com.wenhao.aiservice.aiservicedesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAiFeedbackRequest {

    @NotNull
    private Long userId;

    private Long categoryId;

    @NotBlank
    private String question;

    private String aiAnswer;

    @NotNull
    private Boolean helpful;

    private String feedbackText;
}
