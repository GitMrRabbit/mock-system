package com.mock.server.model.template;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Map;

@Data
public class MockRequestCondition {

    @Field("http_method")
    private String httpMethod;

    @Field("path_pattern")
    private String pathPattern;

    @Field("query_params")
    private Map<String, String> queryParams;

    @Field("headers")
    private Map<String, String> headers;

    @Field("body_pattern")
    private String bodyPattern;

    @Field("match_strategy")
    private String matchStrategy = "EXACT"; // EXACT, REGEX, CONTAINS

    @Field("priority")
    private Integer priority = 1;
}