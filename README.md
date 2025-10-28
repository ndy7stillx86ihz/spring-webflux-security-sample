# Quitck Spring WebFlux OAuth2 Resource Server Sample Setup

Quick setup guide for Spring Security with WebFlux and JWT validation.

## What you need

- Java 17+
- Maven
- An OAuth2 authorization server (like WSO2 Identity Server, Keycloak, etc.)
- A valid JWT access token from your auth server

## Quick Start

### 1. Clone and configure

```bash
cp sample.env .env
```

Edit `.env` with your authorization server URL:

```
AUTHORIZATION_SERVER_ISSUER_URL=https://your-auth-server.com/oauth2/token
```

### 2. Choose your JWT decoder

Open `src/main/java/dev/ndy7stillx86ihz/sb3/config/SecurityConfig.java`

**If your auth server uses `at+jwt` tokens** (WSO2 Identity Server):
```java
jwt.jwtDecoder(atJwtHeaderTypeDecoder())
```

**If your auth server uses standard JWT tokens**:
```java
jwt.jwtDecoder(commonJwtDecoder())
```

### 3. Run the application

```bash
source .env && ./mvnw spring-boot:run
```

Done. The server runs on http://localhost:8080

## Test it

### Option 1: Swagger UI (easiest)

1. Go to http://localhost:8080/swagger-ui.html
2. Click the **Authorize** button (top right)
3. Paste your access token
4. Click **Authorize**
5. Try the `/test/whoami` endpoint

### Option 2: curl

```bash
curl -H "Authorization: Bearer YOUR_TOKEN" http://localhost:8080/test/whoami
```

## Available endpoints

- `GET /test/ping` - public, no auth required
- `GET /test/whoami` - protected, returns your JWT claims
- `/swagger-ui.html` - Swagger UI for testing

## How it works

This project shows you how to:

1. Set up WebFlux with Spring Security
2. Configure OAuth2 resource server
3. Validate JWT tokens from an authorization server
4. Handle both standard JWTs and `at+jwt` type tokens
5. Secure endpoints with authentication
6. Extract JWT claims in your controllers

Check the code:
- `SecurityConfig.java` - Security configuration with two JWT decoders
- `LivenessTestAPIController.java` - Example of public and protected endpoints
- `application.yml` - Spring configuration and Swagger setup
- `SwaggerConfig.java` - Swagger UI with bearer token support
