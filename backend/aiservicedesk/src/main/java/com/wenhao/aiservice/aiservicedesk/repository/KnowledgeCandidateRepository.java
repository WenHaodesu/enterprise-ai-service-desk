package com.wenhao.aiservice.aiservicedesk.repository;

import com.wenhao.aiservice.aiservicedesk.entity.KnowledgeCandidate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KnowledgeCandidateRepository extends JpaRepository<KnowledgeCandidate, Long> {
    List<KnowledgeCandidate> findAllByOrderByCreatedAtDesc();

    boolean existsByTicketId(Long ticketId);
}
