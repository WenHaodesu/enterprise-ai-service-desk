package com.wenhao.aiservice.aiservicedesk.controller;

import com.wenhao.aiservice.aiservicedesk.dto.CategoryResponse;
import com.wenhao.aiservice.aiservicedesk.service.CategoryService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getEnabledCategories() {
        return categoryService.getEnabledCategories();
    }
}
