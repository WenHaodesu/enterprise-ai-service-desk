package com.wenhao.aiservice.aiservicedesk.dto;

import com.wenhao.aiservice.aiservicedesk.enums.TicketStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTicketStatusRequest {

    @NotNull
    private TicketStatus status;

    private Long assigneeId;
}
