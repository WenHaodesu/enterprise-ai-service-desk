package com.wenhao.aiservice.aiservicedesk.controller;

import com.wenhao.aiservice.aiservicedesk.dto.AiFeedbackResponse;
import com.wenhao.aiservice.aiservicedesk.dto.CreateAiFeedbackRequest;
import com.wenhao.aiservice.aiservicedesk.service.AiFeedbackService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
public class AiFeedbackController {

    private final AiFeedbackService aiFeedbackService;

    @PostMapping
    public AiFeedbackResponse createFeedback(@Valid @RequestBody CreateAiFeedbackRequest request) {
        return aiFeedbackService.createFeedback(request);
    }

    @GetMapping
    public List<AiFeedbackResponse> getAllFeedback() {
        return aiFeedbackService.getAllFeedback();
    }

    @GetMapping("/{id}")
    public AiFeedbackResponse getFeedbackById(@PathVariable Long id) {
        return aiFeedbackService.getFeedbackById(id);
    }
}
