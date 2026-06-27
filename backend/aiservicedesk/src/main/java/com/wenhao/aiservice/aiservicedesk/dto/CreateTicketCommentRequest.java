package com.wenhao.aiservice.aiservicedesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTicketCommentRequest {

    @NotNull
    private Long authorId;

    @NotBlank
    private String content;

    private Boolean internal;
}
