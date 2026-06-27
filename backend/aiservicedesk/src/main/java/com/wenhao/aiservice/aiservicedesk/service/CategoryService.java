package com.wenhao.aiservice.aiservicedesk.service;

import com.wenhao.aiservice.aiservicedesk.dto.CategoryResponse;
import com.wenhao.aiservice.aiservicedesk.repository.CategoryRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<CategoryResponse> getEnabledCategories() {
        return categoryRepository.findByEnabledTrueOrderByNameAsc()
                .stream()
                .map(CategoryResponse::from)
                .toList();
    }
}
