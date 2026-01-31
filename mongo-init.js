// Создаем базу данных и пользователя
db = db.getSiblingDB('admin');

// Создаем пользователя администратора
db.createUser({
  user: 'admin',
  pwd: 'admin123',
  roles: [
    { role: 'userAdminAnyDatabase', db: 'admin' },
    { role: 'readWriteAnyDatabase', db: 'admin' },
    { role: 'dbAdminAnyDatabase', db: 'admin' }
  ]
});

// Аутентифицируемся
db.auth('admin', 'admin123');

// Создаем базу данных для mock системы
db = db.getSiblingDB('mockdb');

// Создаем пользователя для приложения
db.createUser({
  user: 'mockapp',
  pwd: 'mockapp123',
  roles: [
    { role: 'readWrite', db: 'mockdb' },
    { role: 'dbAdmin', db: 'mockdb' }
  ]
});

// Создаем коллекции
db.createCollection('mocks');
db.createCollection('mocks_bo');

// Создаем индексы для коллекции mocks
db.mocks.createIndex({ "name": 1 });
db.mocks.createIndex({ "tags": 1 });
db.mocks.createIndex({ "enabled": 1 });
db.mocks.createIndex({ "created_at": -1 });
db.mocks.createIndex({
  "request_conditions.http_method": 1,
  "request_conditions.path_pattern": 1,
  "enabled": 1
});

// Создаем индексы для коллекции mocks_bo
db.mocks_bo.createIndex({ "mock_id": 1 });
db.mocks_bo.createIndex({ "state": 1 });
db.mocks_bo.createIndex({ "expires_at": 1 });
db.mocks_bo.createIndex({ "created_at": -1 });

// Вставляем тестовые данные (опционально)
db.mocks.insertOne({
  name: "Пример заглушки",
  description: "Пример JSON API заглушки",
  enabled: true,
  request_conditions: {
    http_method: "GET",
    path_pattern: "/api/test",
    match_strategy: "EXACT"
  },
  response_template: {
    status_code: 200,
    content_type: "application/json",
    body: '{"message": "Это тестовая заглушка", "status": "success"}'
  },
  created_at: new Date(),
  updated_at: new Date()
});

print('MongoDB успешно инициализирован для mock системы');