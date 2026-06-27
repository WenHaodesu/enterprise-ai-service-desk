package com.wenhao.aiservice.aiservicedesk.dto;

import com.wenhao.aiservice.aiservicedesk.enums.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTicketRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    private Long categoryId;

    private TicketPriority priority;

    @NotNull
    private Long requesterId;

    private Long sourceAiFeedbackId;
}
