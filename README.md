# Система Мокинга

## Обзор

Система Мокинга - это комплексное решение для создания и управления mock API во время разработки и тестирования программного обеспечения. Она предоставляет гибкую платформу для имитации ответов API без необходимости в реальных backend-сервисах, позволяя ускорить циклы разработки, проводить изолированное тестирование и обеспечивать надежные CI/CD пайплайны.

<div align="center">
  <h3>Архитектура Системы Мокинга</h3>
  <img
    src="https://webpuppies.com.sg/wp-content/uploads/2025/07/api-connection-graphic-with-nodes-symbols-digital-design-3d-rendering.jpg"
    alt="Архитектура Системы Мокинга"
    width="400"
    style="border-radius: 50px;"
  >
</div>


## Цель

Система Мокинга служит нескольким критически важным целям в современной разработке программного обеспечения:

- **Ускорение Разработки**: Разработчики frontend могут работать независимо, не ожидая завершения backend API
- **Поддержка Тестирования**: Включает комплексное тестирование API с контролируемыми, предсказуемыми ответами
- **Интеграционное Тестирование**: Предоставляет стабильные mock endpoints для наборов интеграционных тестов
- **Нагрузочное Тестирование**: Имитирует различные сценарии ответов, включая задержки и условия ошибок
- **Документация API**: Служит живой документацией ожидаемого поведения API
- **Командное Сотрудничество**: Позволяет командам работать параллельно над различными компонентами системы

## Архитектура

Система построена с использованием микросервисной архитектуры с тремя основными компонентами:

### 1. Mock Admin API (Порт 8081)
- **Технологии**: <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg" alt="Spring Boot" width="20"/> Spring Boot 2.7.18, <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="Java" width="20"/> Java 11
- **Цель**: Административный REST API для управления mock шаблонами и данными
- **Функции**:
  - CRUD операции для mock шаблонов
  - CRUD операции для экземпляров mock данных
  - Автоматическая очистка истекших mocks
  - Документация Swagger/OpenAPI
  - Интеграция с MongoDB для хранения

### 2. Mock Server (Порт 8080)
- **Технологии**: <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg" alt="Spring Boot" width="20"/> Spring Boot 2.7.18, <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="Java" width="20"/> Java 11
- **Цель**: Сервер времени выполнения, который обрабатывает входящие запросы и возвращает mocked ответы
- **Функции**:
  - Динамическое сопоставление запросов на основе шаблонов
  - Поддержка всех HTTP методов (GET, POST, PUT, DELETE, PATCH и т.д.)
  - Сопоставление заголовков и параметров запроса
  - Имитация задержки ответа
  - Возможности логирования запросов/ответов

### 3. Веб-Интерфейс (Порт 8082)
- **Технологии**: <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg" alt="Spring Boot" width="20"/> Spring Boot 2.7.18 с Thymeleaf, <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="Java" width="20"/> Java 11
- **Цель**: Удобный веб-интерфейс для управления системой
- **Функции**:
  - Панель управления со статистикой системы
  - Управление шаблонами и mock данными
  - Возможности поиска и фильтрации
  - Мониторинг статуса в реальном времени
  - Прямые ссылки на документацию API

### Поддерживающая Инфраструктура
- **MongoDB**: <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/mongodb/mongodb-original.svg" alt="MongoDB" width="20"/> Документная база данных для хранения шаблонов и mock данных
- **Docker**: <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/docker/docker-original.svg" alt="Docker" width="20"/> Контейнеризация для легкого развертывания и масштабирования
- **Docker Compose**: Оркестрация много-контейнерного приложения

## Как Это Работает

### Поток Запросов
1. **Запрос Клиента**: Приложение отправляет HTTP-запрос на Mock Server
2. **Анализ Запроса**: Mock Server извлекает метод, путь, заголовки и тело из запроса
3. **Сопоставление Шаблонов**: Система ищет соответствующие mock шаблоны на основе условий запроса
4. **Получение Данных**: Если шаблон совпадает, соответствующие mock данные извлекаются из MongoDB
5. **Генерация Ответа**: Ответ строится с использованием шаблона и mock данных
6. **Доставка Ответа**: Форматированный ответ возвращается клиенту

### Модель Данных
- **Mock Шаблоны**: Определяют критерии сопоставления запросов и структуру ответа
- **Mock Данные**: Конкретные экземпляры с конкретными параметрами запроса и содержимым ответа
- **Условия Запроса**: HTTP метод, паттерны путей, заголовки, параметры запроса
- **Шаблоны Ответа**: Коды статуса, заголовки, содержимое тела, задержки

## Предварительные Требования

- Docker Engine 20.10+
- Docker Compose 2.0+
- Минимум 4 ГБ ОЗУ
- 10 ГБ свободного места на диске
- Доступные порты 8080, 8081, 8082 и 27017

## Быстрый Старт

### 1. Настройка Окружения
Создайте файл `.env` в корне проекта (пример):

```bash
MONGO_PORT=27017
MONGO_DATABASE=mockdb
MONGO_USERNAME=mockapp
MONGO_PASSWORD=mockapp123
MONGO_HOST=localhost
MONGO_AUTH_DB=admin

ADMIN_API_PORT=8081
MOCK_SERVER_PORT=8080
WEB_INTERFACE_PORT=8082

SPRING_PROFILE=docker
LOG_LEVEL=INFO
```

### 2. Запуск Системы
Выполните скрипт сборки и запуска:

```bash
chmod +x build-and-run.sh
./build-and-run.sh
```

Это выполнит:
- Сборку всех Maven проектов
- Создание Docker образов
- Запуск всех сервисов с MongoDB
- Инициализацию базы данных с примерными данными

### 3. Проверка Установки
Проверьте здоровье сервисов:

```bash
# Здоровье Mock Server
curl http://localhost:8080/mock/health

# Здоровье Admin API
curl http://localhost:8081/admin-api/actuator/health

# Здоровье Веб-Интерфейса
curl http://localhost:8082/api/v1/health
```

## Руководство по Использованию

### Создание Вашего Первого Mock

#### Шаг 1: Доступ к Веб-Интерфейсу
Перейдите по адресу http://localhost:8082 в вашем браузере.

#### Шаг 2: Создание Шаблона
1. Нажмите "Templates" в навигации
2. Нажмите "Create New Template"
3. Заполните детали:
   - Имя: "User API"
   - Описание: "Mock API для управления пользователями"
   - HTTP Метод: GET
   - Паттерн Пути: /api/users
   - Статус Ответа: 200
   - Тип Контента: application/json
   - Тело Ответа: `{"users": [{"id": 1, "name": "Alice Smith"}]}`

#### Шаг 3: Добавление Mock Данных
1. Нажмите "Mock Data" в навигации
2. Нажмите "Create New Mock"
3. Выберите созданный выше шаблон
4. Добавьте конкретные параметры запроса, если нужно
5. Настройте данные ответа

#### Шаг 4: Тестирование Mock
Отправьте запрос для тестирования вашего mock:

```bash
curl -X GET http://localhost:8080/mock/api/users
```

### Продвинутая Конфигурация

#### Стратегии Сопоставления Запросов
- **EXACT**: Точное совпадение пути
- **PATTERN**: Сопоставление по regex паттерну
- **CONTAINS**: Путь содержит подстроку

#### Динамические Ответы
Используйте переменные в шаблонах ответов:

```json
{
  "timestamp": "{{timestamp}}",
  "requestId": "{{requestId}}",
  "userAgent": "{{header.User-Agent}}"
}
```

#### Задержки Ответов
Настройте задержки для имитации сетевой задержки:

```json
{
  "delayMs": 1000
}
```

### Управление API

#### Endpoints Admin API
- `GET /admin-api/api/v1/templates` - Список всех шаблонов
- `POST /admin-api/api/v1/templates` - Создать шаблон
- `GET /admin-api/api/v1/mock-data` - Список всех mock данных
- `POST /admin-api/api/v1/mock-data` - Создать mock данные

#### Программное Использование
```bash
# Создать шаблон
curl -X POST http://localhost:8081/admin-api/api/v1/templates \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Product API",
    "enabled": true,
    "requestConditions": {
      "httpMethod": "GET",
      "pathPattern": "/api/products"
    },
    "responseTemplate": {
      "statusCode": 200,
      "contentType": "application/json",
      "body": "{\"products\": [{\"id\": 1, \"name\": \"Widget\"}]}"
    }
  }'
```

### Мониторинг и Обслуживание

#### Статистика Системы
Получите доступ к панели управления по адресу http://localhost:8082 для просмотра:
- Общее количество шаблонов и активных шаблонов
- Общее количество mock данных и активных mocks
- Статус здоровья системы

#### Логи
Просмотр логов сервисов:

```bash
# Все сервисы
docker-compose logs -f

# Конкретный сервис
docker-compose logs -f mock-server
```

#### Управление Базой Данных
Получите прямой доступ к MongoDB:

```bash
docker exec -it mock-mongodb mongo -u mockapp -p mockapp123 --authenticationDatabase mockdb
```

## Разработка

### Настройка Локальной Разработки
1. Установите Java 11 и Maven
2. Запустите MongoDB локально или через Docker
3. Запустите каждый сервис индивидуально:

```bash
# Mock Admin API
cd mock-admin-api
mvn spring-boot:run

# Mock Server
cd mock-server
mvn spring-boot:run

# Web Interface
cd mock-web-interface
mvn spring-boot:run
```

### Структура Проекта
```
mock-system/
├── mock-admin-api/          # Сервис Admin API
├── mock-server/             # Сервер ответов mock
├── mock-web-interface/      # Веб-интерфейс управления
├── docker-compose.yml       # Оркестрация контейнеров
├── build-and-run.sh         # Скрипт сборки и развертывания
├── mongo-init.js            # Инициализация базы данных
└── .env                     # Конфигурация окружения
```

### Тестирование
Запустите тесты для отдельных сервисов:

```bash
cd mock-admin-api
mvn test

cd mock-server
mvn test

cd mock-web-interface
mvn test
```

## Справочник по Конфигурации

### Переменные Окружения
| Переменная         | По умолчанию | Описание                    |
|--------------------|--------------|-----------------------------|
| MONGO_PORT         | 27017        | Порт MongoDB                |
| MONGO_DATABASE     | mockdb       | Имя базы данных             |
| MONGO_USERNAME     | mockapp      | Пользователь базы данных    |
| MONGO_PASSWORD     | mockapp123   | Пароль базы данных          |
| ADMIN_API_PORT     | 8081         | Порт Admin API              |
| MOCK_SERVER_PORT   | 8080         | Порт Mock Server            |
| WEB_INTERFACE_PORT | 8082         | Порт Веб-Интерфейса         |
| LOG_LEVEL          | INFO         | Уровень логирования         |

### Профили Приложения
- **docker**: Продакшн конфигурация для контейнеров
- **local**: Конфигурация разработки для локальных запусков

## Устранение Неисправностей

### Распространенные Проблемы

#### Сервисы Не Запускаются
- Проверьте, доступны ли порты 8080, 8081, 8082, 27017
- Подтвердите установку Docker и Docker Compose
- Проверьте конфигурацию файла `.env`

#### Mock Не Найден
- Убедитесь, что шаблон включен
- Проверьте условия сопоставления запросов
- Проверьте даты истечения mock данных

#### Проблемы Подключения к Базе Данных
- Подтвердите, что контейнер MongoDB запущен
- Проверьте учетные данные подключения в `.env`
- Проверьте сетевую связность между контейнерами

### Проверки Здоровья
Все сервисы предоставляют endpoints здоровья:
- Mock Server: `/mock/health`
- Admin API: `/admin-api/actuator/health`
- Web Interface: `/api/v1/health`

*Создано с использованием Spring Boot, MongoDB и Docker*

<div align="right">
 <img style="display: inline-block; vertical-align: middle;" src="logo/SL.png" alt="Author" width="70">
</div>
