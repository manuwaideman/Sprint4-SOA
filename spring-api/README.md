# API para Assessor de Investimentos IA - Módulo de Suitability

## 1. Integrantes do Projeto

Gustavo Kawamura RM: 99679
Manoella Hererrias RM: 98906
Felipe Capriotti RM: 98460
Victor Hugo RM: 550996


# API de Perfil de Investidor (Spring Boot)

Esta é uma API RESTful desenvolvida com Spring Boot para o gerenciamento de perfis de investidor. O projeto utiliza Spring Security para proteger os endpoints, com autenticação *stateless* baseada em JSON Web Tokens (JWT).

A API inclui documentação completa via Swagger (OpenAPI 3), validação de entrada de dados e um manipulador de exceções global para respostas de erro claras.

## 🚀 Funcionalidades Principais

* **Autenticação JWT:** Endpoint de login (`/api/auth/login`) que retorna um token JWT para autenticar requisições futuras.
* **CRUD de Perfis:** Operações completas de Criar, Ler, Atualizar e Deletar (CRUD) para os perfis de investidor.
* **Segurança Robusta:** Configuração de Spring Security que protege todos os endpoints (exceto autenticação e documentação).
* **Validação de DTO:** Utiliza `jakarta.validation` nos DTOs de requisição (`PerfilRequestDTO`) para garantir a integridade dos dados.
* **Tratamento Global de Exceções:** Fornece respostas de erro JSON formatadas para falhas de validação.
* **Documentação (Swagger):** Configuração do OpenAPI 3 para documentação interativa da API, que está publicamente acessível.
* **Usuário Padrão:** Um usuário de administrador (`admin`/`123`) está configurado em memória para fins de teste e demonstração.

## 🛠️ Tecnologias Utilizadas

* **Java**
* **Spring Boot**
* **Spring Security**
* **Spring Data JPA**
* **JWT (io.jsonwebtoken):** Para geração e validação de tokens.
* **Lombok:** Para reduzir código boilerplate (ex: `@Data` em `PerfilDeInvestidor`).
* **Jakarta Validation:** Para validação de DTOs.
* **Swagger / OpenAPI 3:** Para documentação da API.
* **H2 Database (sugerido):** (Ou qualquer banco de dados relacional como PostgreSQL, MySQL).

## ⚙️ Configuração e Instalação

### Pré-requisitos

* Java (JDK 17 ou superior)
* Maven ou Gradle
* Um banco de dados (ex: H2, PostgreSQL, MySQL)

### Passos para Executar

1.  **Clone o repositório:**
    ```bash
    git clone <url-do-seu-repositorio>
    cd <nome-do-projeto>
    ```

2.  **Configure o Banco de Dados:**
    Edite o arquivo `src/main/resources/application.properties` (ou `.yml`) para configurar a conexão com seu banco de dados (dataSource).

    *Exemplo para H2 (banco em memória):*
    ```properties
    # Configuração do H2
    spring.datasource.url=jdbc:h2:mem:testdb
    spring.datasource.driverClassName=org.h2.Driver
    spring.datasource.username=sa
    spring.datasource.password=password
    spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
    
    # Habilita o console do H2 em /h2-console
    spring.h2.console.enabled=true
    ```

3.  **Execute o projeto:**
    *Usando Maven:*
    ```bash
    mvn spring-boot:run
    ```
    *Usando Gradle:*
    ```bash
    ./gradlew bootRun
    ```

4.  A API estará disponível em `http://localhost:8080`.

## 🔑 Uso da API

A maior parte dos endpoints desta API é protegida. Para acessá-los, você precisa primeiro se autenticar.

### 1. Autenticação (Login)

Para obter um token JWT, envie uma requisição `POST` para o endpoint de login. Note que este endpoint espera os dados como `application/x-www-form-urlencoded` (parâmetros de formulário) ou query params, e não um JSON body.

**Request `POST /api/auth/login`**

* **Content-Type:** `application/x-www-form-urlencoded`
* **Body (form-data):**
    * `username`: `admin`
    * `password`: `123`

**Response (Sucesso 200 OK):**

A API retornará um token JWT.
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTY3OTk..."
}
