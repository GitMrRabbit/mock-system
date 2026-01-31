package com.mock.admin.controller;

import com.mock.admin.model.MockData;
import com.mock.admin.service.MockDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/mock-data")
@RequiredArgsConstructor
@Tag(name = "Mock Data", description = "API для управления данными заглушек")
public class MockDataController {

    private final MockDataService mockDataService;

    @PostMapping
    @Operation(summary = "Создать данные для заглушки")
    public ResponseEntity<MockData> createMockData(@Valid @RequestBody MockData mockData) {
        return ResponseEntity.ok(mockDataService.createMockData(mockData));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные заглушки")
    public ResponseEntity<MockData> updateMockData(
            @PathVariable String id,
            @Valid @RequestBody MockData mockData) {
        MockData updated = mockDataService.updateMockData(id, mockData);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить данные заглушки по ID")
    public ResponseEntity<MockData> getMockData(@PathVariable String id) {
        return mockDataService.getMockData(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/template/{mockId}")
    @Operation(summary = "Получить данные по шаблону")
    public ResponseEntity<List<MockData>> getMockDataByTemplate(@PathVariable String mockId) {
        return ResponseEntity.ok(mockDataService.getMockDataByTemplate(mockId));
    }

    @PostMapping("/cleanup")
    @Operation(summary = "Очистить просроченные заглушки")
    public ResponseEntity<Void> cleanupExpired() {
        mockDataService.cleanupExpiredMocks();
        return ResponseEntity.ok().build();
    }
}