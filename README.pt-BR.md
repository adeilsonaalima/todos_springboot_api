# 📝 TODO List

🔗 This document is also available in [English (en-US)](./README.md) 🇺🇸.

Simples API de gerenciamento de tarefas (CRUD) para aprendizado de **Spring Boot**, **Spring MVC** e **Spring Data JPA**.

---

### 🛠 Tecnologias
- Spring Boot
- Spring MVC
- Spring Data JPA
- SpringDoc OpenAPI (Swagger)
- MySQL
- Docker & Docker Compose

### 📏 Práticas adotadas
- Princípios de design: **SOLID**, **DRY**, **YAGNI**, **KISS**
- API REST
- Consultas com Spring Data JPA
- Injeção de Dependências (**DIP**)
- Geração automática de documentação **Swagger/OpenAPI**

### 🚀 Como executar
```bash
git clone <URL_DO_REPOSITORIO>
cd todos_springboot_api
docker-compose up --build -d
```

* Certifique-se de que nenhum serviço está rodando na porta 8080
* Tenha instalados: Git, Docker e Docker Compose

Acesse a aplicação em: http://localhost:8080

### 📡 Endpoints da API

Swagger está disponível para testes via navegador: http://localhost:8080/

#### Criar TODO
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

#### Listar TODOs
```bash
curl -X GET "http://localhost:8080/todos"
```

#### Atualizar TODO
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

#### Deletar TODO
```bash
curl -X DELETE "http://localhost:8080/todos/1"
```

