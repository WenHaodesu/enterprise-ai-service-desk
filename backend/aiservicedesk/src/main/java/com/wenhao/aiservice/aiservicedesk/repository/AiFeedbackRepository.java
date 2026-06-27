package com.wenhao.aiservice.aiservicedesk.repository;

import com.wenhao.aiservice.aiservicedesk.entity.AiFeedback;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AiFeedbackRepository extends JpaRepository<AiFeedback, Long> {
    List<AiFeedback> findAllByOrderByCreatedAtDesc();

    long countByHelpful(Boolean helpful);
}
