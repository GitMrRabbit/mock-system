package com.mock.server.model.template;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.web.servlet.mvc.condition.RequestCondition;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@Document(collection = "mocks")
public class MockTemplate {

    @Id
    private String id;

    @Field("name")
    private String name;

    @Field("description")
    private String description;

    @Field("enabled")
    private boolean enabled = true;

    @Field("request_conditions")
    private MockRequestCondition  requestConditions;

    @Field("response_template")
    private MockResponse responseTemplate;

    @Field("created_at")
    private LocalDateTime createdAt;

    @Field("updated_at")
    private LocalDateTime updatedAt;

    @Field("tags")
    private List<String> tags;

    @Field("metadata")
    private Map<String, Object> metadata;
}