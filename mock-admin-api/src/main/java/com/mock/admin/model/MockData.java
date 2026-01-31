package com.mock.admin.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Document(collection = "mocks_bo")
public class MockData {

    @Id
    private String id;

    @Field("mock_id")
    private String mockId;

    @Field("request_params")
    private Map<String, Object> requestParams;

    @Field("response_data")
    private Map<String, Object> responseData;

    @Field("state")
    private String state; // ACTIVE, INACTIVE, ARCHIVED

    @Field("expires_at")
    private LocalDateTime expiresAt;

    @Field("created_at")
    private LocalDateTime createdAt;

    @Field("updated_at")
    private LocalDateTime updatedAt;
}