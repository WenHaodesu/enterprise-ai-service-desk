package com.wenhao.aiservice.aiservicedesk.service;

import com.wenhao.aiservice.aiservicedesk.dto.AiFeedbackResponse;
import com.wenhao.aiservice.aiservicedesk.dto.CreateAiFeedbackRequest;
import com.wenhao.aiservice.aiservicedesk.entity.AiFeedback;
import com.wenhao.aiservice.aiservicedesk.entity.Category;
import com.wenhao.aiservice.aiservicedesk.entity.User;
import com.wenhao.aiservice.aiservicedesk.repository.AiFeedbackRepository;
import com.wenhao.aiservice.aiservicedesk.repository.CategoryRepository;
import com.wenhao.aiservice.aiservicedesk.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AiFeedbackService {

    private final AiFeedbackRepository aiFeedbackRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public AiFeedbackResponse createFeedback(CreateAiFeedbackRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        Category category = findCategoryIfPresent(request.getCategoryId());

        AiFeedback feedback = AiFeedback.builder()
                .user(user)
                .category(category)
                .question(request.getQuestion())
                .aiAnswer(request.getAiAnswer())
                .helpful(request.getHelpful())
                .feedbackText(request.getFeedbackText())
                .convertedToTicket(false)
                .build();

        return AiFeedbackResponse.from(aiFeedbackRepository.save(feedback));
    }

    @Transactional(readOnly = true)
    public List<AiFeedbackResponse> getAllFeedback() {
        return aiFeedbackRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(AiFeedbackResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public AiFeedbackResponse getFeedbackById(Long id) {
        AiFeedback feedback = aiFeedbackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("反馈不存在"));
        return AiFeedbackResponse.from(feedback);
    }

    private Category findCategoryIfPresent(Long id) {
        if (id == null) {
            return null;
        }
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("分类不存在"));
    }
}
