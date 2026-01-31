package com.mock.server.service;

import com.mock.server.model.template.MockTemplate;
import com.mock.server.model.template.MockRequestCondition;
import com.mock.server.repository.MockTemplateRepository;
import com.mock.server.model.MockBO;
import com.mock.server.model.MockRequest;
import com.mock.server.repository.MockBORepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Slf4j
public class MockMatcherService {

    private final MockTemplateRepository templateRepository;
    private final MockBORepository mockBORepository;

    public Optional<MockBO> findMatchingMock(MockRequest mockRequest) {
        log.debug("Finding mock for request: {} {}", mockRequest.getMethod(), mockRequest.getPath());

        // 1. Найти подходящий шаблон
        Optional<MockTemplate> template = findMatchingTemplate(mockRequest);

        if (template.isEmpty()) {
            log.debug("No matching template found");
            return Optional.empty();
        }

        MockTemplate mockTemplate = template.get();
        log.debug("Found template: {}", mockTemplate.getId());

        // 2. Найти соответствующие данные в mocks-bo
        Map<String, Object> requestParams = extractRequestParams(mockRequest);

        return mockBORepository.findByMockIdAndParams(
                mockTemplate.getId(),
                requestParams
        );
    }

    private Optional<MockTemplate> findMatchingTemplate(MockRequest request) {
        List<MockTemplate> activeTemplates = templateRepository.findByEnabledTrue();

        return activeTemplates.stream()
                .filter(template -> matchesTemplate(template, request))
                .sorted((t1, t2) -> Integer.compare(
                        t2.getRequestConditions().getPriority(),
                        t1.getRequestConditions().getPriority()
                ))
                .findFirst();
    }

    private boolean matchesTemplate(MockTemplate template, MockRequest request) {
        MockRequestCondition conditions = template.getRequestConditions();

        // Проверка метода
        if (!conditions.getHttpMethod().equalsIgnoreCase(request.getMethod())) {
            return false;
        }

        // Проверка пути
        if (!matchesPath(conditions.getPathPattern(), request.getPath())) {
            return false;
        }

        // Проверка query параметров
        if (conditions.getQueryParams() != null &&
                !matchesQueryParams(conditions.getQueryParams(), request.getQueryParams())) {
            return false;
        }

        // Проверка заголовков
        if (conditions.getHeaders() != null &&
                !matchesHeaders(conditions.getHeaders(), request.getHeaders())) {
            return false;
        }

        // Проверка тела запроса
        if (conditions.getBodyPattern() != null &&
                !matchesBody(conditions.getBodyPattern(), request.getBody(), conditions.getMatchStrategy())) {
            return false;
        }

        return true;
    }

    private boolean matchesPath(String pattern, String actualPath) {
        if (pattern.equals(actualPath)) {
            return true;
        }

        // Поддержка простых wildcards
        if (pattern.contains("*")) {
            String regex = pattern.replace("*", ".*");
            return Pattern.matches(regex, actualPath);
        }

        return false;
    }

    private boolean matchesQueryParams(Map<String, String> expected, Map<String, String[]> actual) {
        if (expected == null || expected.isEmpty()) {
            return true;
        }

        for (Map.Entry<String, String> entry : expected.entrySet()) {
            String[] actualValues = actual.get(entry.getKey());
            if (actualValues == null || actualValues.length == 0) {
                return false;
            }

            if (!entry.getValue().equals(actualValues[0])) {
                return false;
            }
        }

        return true;
    }

    private boolean matchesHeaders(Map<String, String> expected, Map<String, String> actual) {
        if (expected == null || expected.isEmpty()) {
            return true;
        }

        for (Map.Entry<String, String> entry : expected.entrySet()) {
            String actualValue = actual.get(entry.getKey());
            if (actualValue == null || !actualValue.equals(entry.getValue())) {
                return false;
            }
        }

        return true;
    }

    private boolean matchesBody(String pattern, String actualBody, String strategy) {
        if (actualBody == null) {
            return false;
        }

        switch (strategy.toUpperCase()) {
            case "EXACT":
                return pattern.equals(actualBody);
            case "CONTAINS":
                return actualBody.contains(pattern);
            case "REGEX":
                return Pattern.matches(pattern, actualBody);
            default:
                return pattern.equals(actualBody);
        }
    }

    private Map<String, Object> extractRequestParams(MockRequest request) {
        return Map.of(
                "method", request.getMethod(),
                "path", request.getPath(),
                "queryParams", request.getQueryParams(),
                "headers", request.getHeaders(),
                "body", request.getBody()
        );
    }
}