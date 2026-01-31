package com.mock.admin.controller;

import com.mock.admin.model.MockTemplate;
import com.mock.admin.service.MockTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/templates")
@RequiredArgsConstructor
@Tag(name = "Mock Templates", description = "API для управления шаблонами заглушек")
public class MockTemplateController {

    private final MockTemplateService templateService;

    @PostMapping
    @Operation(summary = "Создать новый шаблон")
    public ResponseEntity<MockTemplate> createTemplate(@Valid @RequestBody MockTemplate template) {
        return ResponseEntity.ok(templateService.createTemplate(template));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить шаблон")
    public ResponseEntity<MockTemplate> updateTemplate(
            @PathVariable String id,
            @Valid @RequestBody MockTemplate template) {
        MockTemplate updated = templateService.updateTemplate(id, template);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить шаблон")
    public ResponseEntity<Void> deleteTemplate(@PathVariable String id) {
        if (templateService.deleteTemplate(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить шаблон по ID")
    public ResponseEntity<MockTemplate> getTemplate(@PathVariable String id) {
        return templateService.getTemplate(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Получить все шаблоны")
    public ResponseEntity<List<MockTemplate>> getAllTemplates() {
        return ResponseEntity.ok(templateService.getAllTemplates());
    }

    @GetMapping("/active")
    @Operation(summary = "Получить активные шаблоны")
    public ResponseEntity<List<MockTemplate>> getActiveTemplates() {
        return ResponseEntity.ok(templateService.getActiveTemplates());
    }
}