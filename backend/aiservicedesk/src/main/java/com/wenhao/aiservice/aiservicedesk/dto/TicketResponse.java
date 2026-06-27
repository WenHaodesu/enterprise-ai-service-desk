package com.wenhao.aiservice.aiservicedesk.dto;

import com.wenhao.aiservice.aiservicedesk.entity.Ticket;
import com.wenhao.aiservice.aiservicedesk.enums.TicketPriority;
import com.wenhao.aiservice.aiservicedesk.enums.TicketStatus;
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
public class TicketResponse {

    private Long id;
    private String title;
    private String description;
    private TicketStatus status;
    private TicketPriority priority;
    private Long requesterId;
    private String requesterName;
    private Long assigneeId;
    private String assigneeName;
    private Long categoryId;
    private String categoryName;
    private Long sourceAiFeedbackId;
    private LocalDateTime resolvedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static TicketResponse from(Ticket ticket) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .title(ticket.getTitle())
                .description(ticket.getDescription())
                .status(ticket.getStatus())
                .priority(ticket.getPriority())
                .requesterId(ticket.getRequester().getId())
                .requesterName(ticket.getRequester().getDisplayName())
                .assigneeId(ticket.getAssignee() == null ? null : ticket.getAssignee().getId())
                .assigneeName(ticket.getAssignee() == null ? null : ticket.getAssignee().getDisplayName())
                .categoryId(ticket.getCategory() == null ? null : ticket.getCategory().getId())
                .categoryName(ticket.getCategory() == null ? null : ticket.getCategory().getName())
                .sourceAiFeedbackId(ticket.getSourceAiFeedback() == null ? null : ticket.getSourceAiFeedback().getId())
                .resolvedAt(ticket.getResolvedAt())
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }
}
