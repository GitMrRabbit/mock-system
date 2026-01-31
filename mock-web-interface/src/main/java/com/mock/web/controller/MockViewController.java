package com.mock.web.controller;

import com.mock.web.model.MockBO;
import com.mock.web.model.template.MockTemplate;
import com.mock.web.repository.MockTemplateRepository;
import com.mock.web.repository.MockBORepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MockViewController {

    private final MockTemplateRepository templateRepository;
    private final MockBORepository mockBORepository;

    @GetMapping("/")
    public String index(Model model) {
        List<MockTemplate> templates = templateRepository.findAll();
        List<MockBO> mockData = mockBORepository.findAll();

        long activeTemplates = templates.stream()
                .filter(MockTemplate::isEnabled)
                .count();
        long activeMocks = mockData.stream()
                .filter(m -> "ACTIVE".equals(m.getState()))
                .count();

        model.addAttribute("templates", templates);
        model.addAttribute("mockData", mockData);
        model.addAttribute("activeTemplates", activeTemplates);
        model.addAttribute("activeMocks", activeMocks);
        model.addAttribute("totalTemplates", templates.size());
        model.addAttribute("totalMocks", mockData.size());

        return "index";
    }

    @GetMapping("/templates")
    public String templates(Model model) {
        model.addAttribute("templates", templateRepository.findAll());
        return "templates";
    }

    @GetMapping("/templates/{id}")
    public String templateDetail(@PathVariable String id, Model model) {
        return templateRepository.findById(id)
                .map(template -> {
                    model.addAttribute("template", template);

                    // Найти связанные моки
                    List<MockBO> relatedMocks = mockBORepository.findByMockId(id);
                    model.addAttribute("relatedMocks", relatedMocks);

                    return "template-detail";
                })
                .orElse("redirect:/templates");
    }

    @GetMapping("/mocks")
    public String mocks(Model model) {
        model.addAttribute("mocks", mockBORepository.findAll());
        return "mocks";
    }

    @GetMapping("/mocks/{id}")
    public String mockDetail(@PathVariable String id, Model model) {
        return mockBORepository.findById(id)
                .map(mock -> {
                    model.addAttribute("mock", mock);

                    // Получить связанный шаблон
                    templateRepository.findById(mock.getMockId())
                            .ifPresent(template ->
                                    model.addAttribute("template", template));

                    return "mock-detail";
                })
                .orElse("redirect:/mocks");
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String query, Model model) {
        List<MockTemplate> templates;
        List<MockBO> mocks;

        if (query == null || query.trim().isEmpty()) {
            templates = templateRepository.findAll();
            mocks = mockBORepository.findAll();
        } else {
            templates = templateRepository.findByNameContainingIgnoreCase(query);
            // Для MockBO можно добавить поиск по ID или состоянию
            mocks = mockBORepository.findAll();
        }

        model.addAttribute("query", query);
        model.addAttribute("templates", templates);
        model.addAttribute("mocks", mocks);
        model.addAttribute("templatesCount", templates.size());
        model.addAttribute("mocksCount", mocks.size());

        return "search";
    }

    @GetMapping("/stats")
    public String stats(Model model) {
        long totalTemplates = templateRepository.count();
        long activeTemplates = templateRepository.countByEnabledTrue();
        long totalMocks = mockBORepository.count();
        long activeMocks = mockBORepository.countByState("ACTIVE");

        model.addAttribute("totalTemplates", totalTemplates);
        model.addAttribute("activeTemplates", activeTemplates);
        model.addAttribute("totalMocks", totalMocks);
        model.addAttribute("activeMocks", activeMocks);
        model.addAttribute("inactiveTemplates", totalTemplates - activeTemplates);
        model.addAttribute("inactiveMocks", totalMocks - activeMocks);

        return "stats";
    }
}