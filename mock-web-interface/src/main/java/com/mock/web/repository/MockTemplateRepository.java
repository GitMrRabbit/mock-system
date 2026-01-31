package com.mock.web.repository;

import com.mock.web.model.template.MockTemplate;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MockTemplateRepository extends MongoRepository<MockTemplate, String> {

    List<MockTemplate> findByEnabledTrue();

    List<MockTemplate> findByNameContainingIgnoreCase(String name);

    List<MockTemplate> findByTagsIn(List<String> tags);

    long countByEnabledTrue();
}