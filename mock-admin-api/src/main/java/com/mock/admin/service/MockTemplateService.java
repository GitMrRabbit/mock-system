package com.mock.admin.service;

import com.mock.admin.model.MockTemplate;
import com.mock.admin.repository.MockTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MockTemplateService {

    private final MockTemplateRepository repository;

    public MockTemplate createTemplate(MockTemplate template) {
        template.setCreatedAt(LocalDateTime.now());
        template.setUpdatedAt(LocalDateTime.now());
        return repository.save(template);
    }

    public MockTemplate updateTemplate(String id, MockTemplate template) {
        Optional<MockTemplate> existing = repository.findById(id);
        if (existing.isPresent()) {
            MockTemplate existingTemplate = existing.get();
            existingTemplate.setName(template.getName());
            existingTemplate.setDescription(template.getDescription());
            existingTemplate.setRequestConditions(template.getRequestConditions());
            existingTemplate.setResponseTemplate(template.getResponseTemplate());
            existingTemplate.setEnabled(template.isEnabled());
            existingTemplate.setTags(template.getTags());
            existingTemplate.setMetadata(template.getMetadata());
            existingTemplate.setUpdatedAt(LocalDateTime.now());
            return repository.save(existingTemplate);
        }
        return null;
    }

    public boolean deleteTemplate(String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<MockTemplate> getTemplate(String id) {
        return repository.findById(id);
    }

    public List<MockTemplate> getAllTemplates() {
        return repository.findAll();
    }

    public List<MockTemplate> getActiveTemplates() {
        return repository.findByEnabledTrue();
    }
}