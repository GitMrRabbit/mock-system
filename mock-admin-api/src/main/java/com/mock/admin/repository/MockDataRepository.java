package com.mock.admin.repository;

import com.mock.admin.model.MockData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MockDataRepository extends MongoRepository<MockData, String> {

    List<MockData> findByMockId(String mockId);

    List<MockData> findByState(String state);

    List<MockData> findByExpiresAtBefore(LocalDateTime date);
}