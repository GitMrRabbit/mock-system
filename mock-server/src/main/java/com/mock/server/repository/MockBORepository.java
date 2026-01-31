package com.mock.server.repository;

import com.mock.server.model.MockBO;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface MockBORepository extends MongoRepository<MockBO, String> {

    @Query("{'mock_id': ?0, 'state': 'ACTIVE'}")
    List<MockBO> findByMockIdAndActive(String mockId);

    @Query("{'mock_id': ?0, 'request_params': ?1, 'state': 'ACTIVE'}")
    Optional<MockBO> findByMockIdAndParams(String mockId, Map<String, Object> requestParams);

    @Query("{'state': 'ACTIVE'}")
    List<MockBO> findAllActive();
}