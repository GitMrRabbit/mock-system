package com.mock.web.repository;

import com.mock.web.model.MockBO;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MockBORepository extends MongoRepository<MockBO, String> {

    List<MockBO> findByMockId(String mockId);

    List<MockBO> findByState(String state);

    @Query("{'state': 'ACTIVE'}")
    List<MockBO> findAllActive();

    List<MockBO> findByExpiresAtBefore(LocalDateTime date);

    long countByState(String state);
}