package com.mock.server.controller;

import com.mock.server.model.template.MockTemplate;
import com.mock.server.repository.MockTemplateRepository;
import com.mock.server.model.MockRequest;
import com.mock.server.model.MockBO;
import com.mock.server.service.MockMatcherService;
import com.mock.server.service.ResponseBuilderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/**")
@RequiredArgsConstructor
@Slf4j
public class MockController {

    private final MockMatcherService mockMatcherService;
    private final ResponseBuilderService responseBuilderService;
    private final MockTemplateRepository templateRepository;

    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST,
            RequestMethod.PUT, RequestMethod.DELETE,
            RequestMethod.PATCH, RequestMethod.OPTIONS,
            RequestMethod.HEAD})
    public ResponseEntity<String> handleRequest(
            HttpServletRequest request,
            @RequestBody(required = false) String body,
            @RequestParam Map<String, String[]> queryParams) {

        // Создать объект запроса
        MockRequest mockRequest = createMockRequest(request, body, queryParams);

        log.info("Received request: {} {} from {}",
                mockRequest.getMethod(),
                mockRequest.getPath(),
                request.getRemoteAddr());

        // Найти подходящую заглушку
        Optional<MockBO> mockBO = mockMatcherService.findMatchingMock(mockRequest);

        if (mockBO.isPresent()) {
            log.info("Found mock: {} for template: {}",
                    mockBO.get().getId(),
                    mockBO.get().getMockId());

            // Найти шаблон ответа
            Optional<MockTemplate> template = templateRepository.findById(
                    mockBO.get().getMockId());

            if (template.isPresent()) {
                // Построить и вернуть ответ
                return responseBuilderService.buildResponse(
                        mockBO.get(),
                        template.get().getResponseTemplate()
                );
            } else {
                log.warn("Template not found for mock: {}", mockBO.get().getMockId());
            }
        }

        log.warn("Mock not found for: {} {}",
                mockRequest.getMethod(),
                mockRequest.getPath());

        // Вернуть заглушку по умолчанию
        return ResponseEntity
                .status(404)
                .body("{\"error\": \"Mock not found\", \"path\": \"" +
                        mockRequest.getPath() + "\", \"method\": \"" +
                        mockRequest.getMethod() + "\"}");
    }

    private MockRequest createMockRequest(
            HttpServletRequest request,
            String body,
            Map<String, String[]> queryParams) {

        MockRequest mockRequest = new MockRequest();
        mockRequest.setMethod(request.getMethod());
        mockRequest.setPath(request.getRequestURI());
        mockRequest.setBody(body);
        mockRequest.setQueryParams(queryParams);

        // Извлечь заголовки
        Map<String, String> headers = new HashMap<>();
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            headers.put(headerName, request.getHeader(headerName));
        }
        mockRequest.setHeaders(headers);

        return mockRequest;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("{\"status\": \"UP\", \"service\": \"mock-server\"}");
    }

    @GetMapping("/info")
    public ResponseEntity<String> info() {
        long templateCount = templateRepository.count();
        long activeTemplateCount = templateRepository.findByEnabledTrue().size();

        return ResponseEntity.ok(
                String.format("{\"templates\": %d, \"activeTemplates\": %d}",
                        templateCount, activeTemplateCount)
        );
    }
}