# VetFlow

API REST para gerenciamento de animais e tutores, desenvolvida com Java e Spring Boot. O projeto oferece autenticação, gerenciamento de usuários e operações de cadastro, consulta, atualização e remoção de animais, com controle de acesso para proteger os registros.

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- PostgreSQL
- Flyway
- Maven
- Lombok
- Bean Validation
- JUnit
- Mockito
- Testcontainers

## Funcionalidades

- Cadastro de usuários
- Autenticação e login
- Autorização baseada em Spring Security
- Tokens JWT e renovação de tokens
- Exclusão de conta/token
- Cadastro de animais vinculados ao tutor autenticado
- Listagem paginada de animais
- Atualização e remoção de animais com validação de propriedade
- Validação dos dados de entrada
- Persistência em PostgreSQL e versionamento de banco com Flyway

## Requisitos

- Java 21+
- Maven
- PostgreSQL

## Configuração

1. Clone o repositório:

```bash
git clone https://github.com/JoaoVitorAlves-dev/VetFlow.git
cd VetFlow
```

2. Crie um banco de dados PostgreSQL chamado `vetflow`.

3. Configure as propriedades de conexão e JWT em `src/main/resources/application.properties`. Use valores locais e não compartilhe credenciais ou segredos reais:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vetflow
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.datasource.driver-class-name=org.postgresql.Driver

jwt.secret=SUBSTITUA_POR_UM_SEGREDO_FORTE
jwt.expiration=86400000
jwt.expiration.in.days=7
```

## Execução

Execute a aplicação com Maven:

```bash
./mvnw spring-boot:run
```

Ou execute a classe principal pelo IntelliJ IDEA.

## Endpoints

### Autenticação

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/auth/register` | Cadastro de usuário |
| POST | `/auth/login` | Autenticação e obtenção de tokens |
| POST | `/auth/refresh` | Renovação de token |
| DELETE | `/auth/delete` | Remoção do token/conta conforme fluxo de autenticação |

### Animais

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/animal/listar` | Listagem paginada de animais |
| POST | `/animal/criar` | Cadastro de animal |
| PUT | `/animal/atualizar/{id}` | Atualização de animal |
| DELETE | `/animal/deletar/{id}` | Remoção de animal |

Os endpoints protegidos exigem autenticação. A atualização e a remoção verificam se o animal pertence ao usuário autenticado.

## Testes

Execute os testes automatizados:

```bash
./mvnw test
```

O projeto inclui dependências para testes com JUnit, Mockito e Testcontainers.

## Objetivo

Projeto desenvolvido para praticar construção de APIs REST com Spring Boot, autenticação e autorização, persistência relacional, validação, organização em camadas e testes automatizados.

## Autor

João Vitor Alves

GitHub: [JoaoVitorAlves-dev](https://github.com/JoaoVitorAlves-dev)
