package com.mock.server.model.template;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Map;

@Data
public class MockResponse {

    @Field("status_code")
    private Integer statusCode = 200;

    @Field("headers")
    private Map<String, String> headers;

    @Field("body")
    private String body;

    @Field("content_type")
    private String contentType = "application/json";

    @Field("delay_ms")
    private Long delayMs = 0L;

    @Field("dynamic_variables")
    private Map<String, String> dynamicVariables;
}