package com.wenhao.aiservice.aiservicedesk.controller;

import com.wenhao.aiservice.aiservicedesk.dto.CreateTicketCommentRequest;
import com.wenhao.aiservice.aiservicedesk.dto.CreateTicketRequest;
import com.wenhao.aiservice.aiservicedesk.dto.TicketDetailResponse;
import com.wenhao.aiservice.aiservicedesk.dto.TicketCommentResponse;
import com.wenhao.aiservice.aiservicedesk.dto.TicketResponse;
import com.wenhao.aiservice.aiservicedesk.dto.UpdateTicketStatusRequest;
import com.wenhao.aiservice.aiservicedesk.service.TicketService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public TicketResponse createTicket(@Valid @RequestBody CreateTicketRequest request) {
        return ticketService.createTicket(request);
    }

    @GetMapping
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    public TicketDetailResponse getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    @PutMapping("/{id}/status")
    public TicketResponse updateTicketStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTicketStatusRequest request
    ) {
        return ticketService.updateTicketStatus(id, request);
    }

    @PostMapping("/{id}/comments")
    public TicketCommentResponse addComment(
            @PathVariable Long id,
            @Valid @RequestBody CreateTicketCommentRequest request
    ) {
        return ticketService.addComment(id, request);
    }
}
