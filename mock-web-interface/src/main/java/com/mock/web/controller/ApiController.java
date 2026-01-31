package com.mock.web.controller;

import com.mock.web.model.MockBO;
import com.mock.web.model.template.MockTemplate;
import com.mock.web.service.MockDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ApiController {

    private final MockDataService mockDataService;

    @GetMapping("/templates")
    public ResponseEntity<List<MockTemplate>> getAllTemplates() {
        return ResponseEntity.ok(mockDataService.getAllTemplates());
    }

    @GetMapping("/templates/{id}")
    public ResponseEntity<MockTemplate> getTemplate(@PathVariable String id) {
        return mockDataService.getTemplateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/mocks")
    public ResponseEntity<List<MockBO>> getAllMocks() {
        return ResponseEntity.ok(mockDataService.getAllMockData());
    }

    @GetMapping("/mocks/{id}")
    public ResponseEntity<MockBO> getMock(@PathVariable String id) {
        return mockDataService.getMockDataById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalTemplates", mockDataService.getTotalTemplateCount());
        stats.put("activeTemplates", mockDataService.getActiveTemplateCount());
        stats.put("totalMocks", mockDataService.getTotalMockCount());
        stats.put("activeMocks", mockDataService.getActiveMockCount());

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "mock-web-interface");
        return ResponseEntity.ok(health);
    }
}