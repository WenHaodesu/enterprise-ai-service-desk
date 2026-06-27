package com.wenhao.aiservice.aiservicedesk.controller;

import com.wenhao.aiservice.aiservicedesk.dto.CreateKnowledgeCandidateRequest;
import com.wenhao.aiservice.aiservicedesk.dto.KnowledgeCandidateResponse;
import com.wenhao.aiservice.aiservicedesk.dto.UpdateKnowledgeCandidateStatusRequest;
import com.wenhao.aiservice.aiservicedesk.service.KnowledgeCandidateService;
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
@RequestMapping("/api/knowledge-candidates")
@RequiredArgsConstructor
public class KnowledgeCandidateController {

    private final KnowledgeCandidateService knowledgeCandidateService;

    @PostMapping
    public KnowledgeCandidateResponse createCandidate(@Valid @RequestBody CreateKnowledgeCandidateRequest request) {
        return knowledgeCandidateService.createCandidate(request);
    }

    @GetMapping
    public List<KnowledgeCandidateResponse> getAllCandidates() {
        return knowledgeCandidateService.getAllCandidates();
    }

    @PutMapping("/{id}/status")
    public KnowledgeCandidateResponse updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateKnowledgeCandidateStatusRequest request
    ) {
        return knowledgeCandidateService.updateStatus(id, request);
    }
}
