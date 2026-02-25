# 📝 TODO List

🔗 Este documento também está disponível em [Português (pt-BR)](./README.pt-BR.md) 🇧🇷.

Simple task management API (CRUD) for learning **Spring Boot**, **Spring MVC**, and **Spring Data JPA**.

---

### 🛠 Technologies
- Spring Boot
- Spring MVC
- Spring Data JPA
- SpringDoc OpenAPI (Swagger)
- MySQL
- Docker & Docker Compose

### 📏 Best Practices
- Design principles: **SOLID**, **DRY**, **YAGNI**, **KISS**
- RESTful API
- Queries using Spring Data JPA
- Dependency Injection (**DIP**)
- Automatic Swagger/OpenAPI documentation

### 🚀 How to Run
```bash
git clone <REPO_URL>
cd todos_springboot_api
docker-compose up --build -d
```

* Make sure no service is running on port 8080
* Ensure Git, Docker, and Docker Compose are installed

Access the app at: http://localhost:8080

### 📡 API Endpoints

Swagger UI is available for testing: http://localhost:8080/

#### Create TODO
```bash
curl -X POST "http://localhost:8080/todos" \
-H "Content-Type: application/json" \
-d '{
  "name": "TODO",
  "description": "DESCRIPTION",
  "accomplished": false,
  "priority": 1
}'
```

#### List TODOs
```bash
curl -X GET "http://localhost:8080/todos"
```

#### Update TODO
```bash
curl -X PUT "http://localhost:8080/todos" \
-H "Content-Type: application/json" \
-d '{
  "id": 2,
  "name": "UPDATED TODO",
  "description": "UPDATED DESCRIPTION",
  "accomplished": true,
  "priority": 2
}'
```

#### Delete TODO
```bash
curl -X DELETE "http://localhost:8080/todos/1"
```