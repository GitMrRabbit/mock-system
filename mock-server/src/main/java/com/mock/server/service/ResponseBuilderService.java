package com.mock.server.service;

import com.mock.server.model.template.MockResponse;
import com.mock.server.model.MockBO;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ResponseBuilderService {

    private final ObjectMapper objectMapper;

    public ResponseEntity<String> buildResponse(MockBO mockBO, MockResponse templateResponse) {
        try {
            // Добавить задержку если есть
            if (templateResponse.getDelayMs() != null && templateResponse.getDelayMs() > 0) {
                Thread.sleep(templateResponse.getDelayMs());
            }

            // Построить тело ответа
            String responseBody = buildResponseBody(templateResponse.getBody(), mockBO);

            // Построить заголовки
            HttpHeaders headers = buildHeaders(templateResponse);

            // Вернуть ответ
            return ResponseEntity
                    .status(templateResponse.getStatusCode() != null ?
                            templateResponse.getStatusCode() : 200)
                    .headers(headers)
                    .body(responseBody);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return ResponseEntity
                    .internalServerError()
                    .body("{\"error\": \"Response interrupted\"}");
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body("{\"error\": \"Failed to build response: " + e.getMessage() + "\"}");
        }
    }

    private String buildResponseBody(String templateBody, MockBO mockBO) {
        if (templateBody == null) {
            return "{}";
        }

        try {
            // Заменить переменные в шаблоне
            String result = templateBody;

            if (mockBO.getResponseData() != null) {
                for (Map.Entry<String, Object> entry : mockBO.getResponseData().entrySet()) {
                    String placeholder = "${" + entry.getKey() + "}";
                    if (entry.getValue() != null) {
                        result = result.replace(placeholder,
                                objectMapper.writeValueAsString(entry.getValue()));
                    }
                }
            }

            return result;
        } catch (Exception e) {
            log.warn("Failed to build response body, returning template as is", e);
            return templateBody;
        }
    }

    private HttpHeaders buildHeaders(MockResponse templateResponse) {
        HttpHeaders headers = new HttpHeaders();

        if (templateResponse.getHeaders() != null) {
            templateResponse.getHeaders().forEach(headers::add);
        }

        // Установить Content-Type по умолчанию если не задан
        if (headers.getContentType() == null && templateResponse.getContentType() != null) {
            try {
                headers.setContentType(MediaType.parseMediaType(
                        templateResponse.getContentType()));
            } catch (Exception e) {
                headers.setContentType(MediaType.APPLICATION_JSON);
            }
        }

        return headers;
    }

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ResponseBuilderService.class);
}