package com.mock.admin.service;

import com.mock.admin.model.MockData;
import com.mock.admin.repository.MockDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MockDataService {

    private final MockDataRepository repository;

    public MockData createMockData(MockData mockData) {
        mockData.setCreatedAt(LocalDateTime.now());
        mockData.setUpdatedAt(LocalDateTime.now());
        mockData.setState("ACTIVE");
        return repository.save(mockData);
    }

    public MockData updateMockData(String id, MockData mockData) {
        Optional<MockData> existing = repository.findById(id);
        if (existing.isPresent()) {
            MockData existingData = existing.get();
            existingData.setRequestParams(mockData.getRequestParams());
            existingData.setResponseData(mockData.getResponseData());
            existingData.setState(mockData.getState());
            existingData.setExpiresAt(mockData.getExpiresAt());
            existingData.setUpdatedAt(LocalDateTime.now());
            return repository.save(existingData);
        }
        return null;
    }

    public Optional<MockData> getMockData(String id) {
        return repository.findById(id);
    }

    public List<MockData> getMockDataByTemplate(String mockId) {
        return repository.findByMockId(mockId);
    }

    public void cleanupExpiredMocks() {
        List<MockData> expired = repository.findByExpiresAtBefore(LocalDateTime.now());
        for (MockData mock : expired) {
            mock.setState("EXPIRED");
            repository.save(mock);
        }
    }
}