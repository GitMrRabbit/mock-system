package com.mock.web.service;

import com.mock.web.model.MockBO;
import com.mock.web.model.template.MockTemplate;
import com.mock.web.repository.MockBORepository;
import com.mock.web.repository.MockTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MockDataService {

    private final MockTemplateRepository templateRepository;
    private final MockBORepository mockBORepository;

    public List<MockTemplate> getAllTemplates() {
        return templateRepository.findAll();
    }

    public Optional<MockTemplate> getTemplateById(String id) {
        return templateRepository.findById(id);
    }

    public long getActiveTemplateCount() {
        return templateRepository.countByEnabledTrue();
    }

    public long getTotalTemplateCount() {
        return templateRepository.count();
    }

    public List<MockBO> getAllMockData() {
        return mockBORepository.findAll();
    }

    public Optional<MockBO> getMockDataById(String id) {
        return mockBORepository.findById(id);
    }

    public List<MockBO> getMockDataByTemplate(String mockId) {
        return mockBORepository.findByMockId(mockId);
    }

    public long getActiveMockCount() {
        return mockBORepository.countByState("ACTIVE");
    }

    public long getTotalMockCount() {
        return mockBORepository.count();
    }

    public List<MockTemplate> searchTemplates(String name) {
        if (name == null || name.trim().isEmpty()) {
            return templateRepository.findAll();
        }
        return templateRepository.findByNameContainingIgnoreCase(name);
    }
}