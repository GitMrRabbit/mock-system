package com.mock.server.model;

import lombok.Data;

import java.util.Map;

@Data
public class MockRequest {

    private String path;
    private String method;
    private Map<String, String> headers;
    private Map<String, String[]> queryParams;
    private String body;
    private Map<String, Object> pathVariables;
}