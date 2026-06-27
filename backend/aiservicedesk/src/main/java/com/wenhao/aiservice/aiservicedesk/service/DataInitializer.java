package com.wenhao.aiservice.aiservicedesk.service;

import com.wenhao.aiservice.aiservicedesk.entity.Category;
import com.wenhao.aiservice.aiservicedesk.entity.User;
import com.wenhao.aiservice.aiservicedesk.enums.UserRole;
import com.wenhao.aiservice.aiservicedesk.repository.CategoryRepository;
import com.wenhao.aiservice.aiservicedesk.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) {
        initCategories();
        initDemoUsers();
    }

    private void initCategories() {
        if (categoryRepository.count() > 0) {
            return;
        }

        List<Category> defaultCategories = List.of(
                createCategory("IT 支持", "电脑、网络、办公设备等 IT 支持问题"),
                createCategory("账号权限", "账号开通、权限申请、密码重置等问题"),
                createCategory("人事行政", "入职、考勤、办公行政等问题"),
                createCategory("报销审批", "报销流程、审批进度、单据规范等问题"),
                createCategory("数据安全", "数据访问、敏感信息、安全合规等问题"),
                createCategory("AI 工具使用", "企业内部 AI 工具使用和效果反馈问题"),
                createCategory("其他", "无法归类到以上类型的问题")
        );

        categoryRepository.saveAll(defaultCategories);
    }

    private void initDemoUsers() {
        if (!userRepository.existsByUsername("employee01")) {
            userRepository.save(User.builder()
                    .username("employee01")
                    .displayName("员工用户")
                    .email("employee01@example.com")
                    .department("业务部门")
                    .role(UserRole.EMPLOYEE)
                    .build());
        }

        if (!userRepository.existsByUsername("admin01")) {
            userRepository.save(User.builder()
                    .username("admin01")
                    .displayName("管理员用户")
                    .email("admin01@example.com")
                    .department("服务台管理组")
                    .role(UserRole.ADMIN)
                    .build());
        }
    }

    private Category createCategory(String name, String description) {
        return Category.builder()
                .name(name)
                .description(description)
                .enabled(true)
                .build();
    }
}
