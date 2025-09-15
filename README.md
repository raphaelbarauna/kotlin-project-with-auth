# Task Manager

Um sistema de gerenciamento de tarefas diárias desenvolvido com Kotlin e Spring Boot.

## Funcionalidades

- Autenticação de usuários (registro e login)
- Gerenciamento de grupos de usuários
- Criação e gerenciamento de tarefas
- Sistema de alertas para tarefas
- Priorização de tarefas
- Acompanhamento de status das tarefas

## Requisitos

- JDK 17 ou superior
- PostgreSQL 12 ou superior
- Gradle 7.x ou superior

## Configuração

1. Clone o repositório:
```bash
git clone <repository-url>
cd task-manager
```

2. Configure o banco de dados PostgreSQL:
```sql
CREATE DATABASE taskmanager;
```

3. Configure as credenciais do banco de dados em `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/taskmanager
    username: seu_usuario
    password: sua_senha
```

4. Configure a chave secreta do JWT em `src/main/resources/application.yml`:
```yaml
jwt:
  secret: sua_chave_secreta_aqui
  expiration: 86400000 # 24 horas em milissegundos
```

## Executando o projeto

1. Execute o projeto usando Gradle:
```bash
./gradlew bootRun
```

2. O servidor estará disponível em `http://localhost:8080`

## APIs Disponíveis

### Autenticação

- `POST /api/auth/register` - Registrar novo usuário
- `POST /api/auth/login` - Login de usuário

### Tarefas

- `POST /api/tasks` - Criar nova tarefa
- `GET /api/tasks` - Listar tarefas do usuário
- `PUT /api/tasks/{taskId}` - Atualizar tarefa
- `POST /api/tasks/{taskId}/complete` - Marcar tarefa como concluída

### Grupos

- `POST /api/groups` - Criar novo grupo
- `GET /api/groups` - Listar grupos do usuário
- `POST /api/groups/{groupId}/users` - Adicionar usuário ao grupo

### Alertas

- `POST /api/tasks/{taskId}/alerts` - Criar alerta para tarefa
- `GET /api/tasks/{taskId}/alerts` - Listar alertas da tarefa
- `PUT /api/alerts/{alertId}/read` - Marcar alerta como lido

## Segurança

O sistema utiliza autenticação JWT (JSON Web Token). Para acessar endpoints protegidos, inclua o token JWT no header da requisição:

```
Authorization: Bearer seu_token_jwt
``` 