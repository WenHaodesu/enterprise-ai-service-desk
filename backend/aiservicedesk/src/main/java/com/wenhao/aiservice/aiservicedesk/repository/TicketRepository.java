package com.wenhao.aiservice.aiservicedesk.repository;

import com.wenhao.aiservice.aiservicedesk.entity.Ticket;
import com.wenhao.aiservice.aiservicedesk.enums.TicketStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findAllByOrderByCreatedAtDesc();

    long countByStatus(TicketStatus status);

    boolean existsBySourceAiFeedbackId(Long sourceAiFeedbackId);
}
