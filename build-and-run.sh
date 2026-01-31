#!/bin/bash

echo "=== Building Mock System ==="

# Сборка всех проектов
echo "Building mock-admin-api..."
cd mock-admin-api
mvn clean package -DskipTests
cd ..

echo "Building mock-server..."
cd mock-server
mvn clean package -DskipTests
cd ..

echo "Building mock-web-interface..."
cd mock-web-interface
mvn clean package -DskipTests
cd ..

echo "=== Building Docker Images ==="
docker-compose build

echo "=== Starting Services ==="
docker-compose up -d

echo "=== Services Status ==="
docker-compose ps

echo "=== Waiting for services to start ==="
sleep 10

echo "=== Checking services health ==="
echo "MongoDB: localhost:27017"
echo "Mock Server: http://localhost:8080/mock"
echo "Admin API: http://localhost:8081/admin-api"
echo "Web Interface: http://localhost:8082"
echo ""
echo "To view logs: docker-compose logs -f"
echo "To stop: docker-compose down"