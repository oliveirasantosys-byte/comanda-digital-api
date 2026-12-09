# Comanda Digital — API (Spring Boot)

Back-end do Comanda Digital (Dark Kitchen) — Trabalho Full-Stack, UNASP SP 2026/2.

**Stack:** Java 17 · Spring Boot 3.3 · Spring Data JPA · Spring Security + JWT · Flyway · PostgreSQL · SpringDoc (Swagger)

## URLs de produção
- Front-end: _(preencher)_
- API: _(preencher)_ — Swagger em `/swagger-ui.html`
- Login admin (seed): `admin@email.com` / `senha123`

## Rodando localmente
1. Crie o banco: `createdb comanda_digital` (PostgreSQL 15+).
2. `mvn spring-boot:run -Dspring-boot.run.profiles=dev`
3. Swagger: http://localhost:8080/swagger-ui.html

O Flyway cria as tabelas (`V1`) e popula admin, categorias, ingredientes, 5 pratos com ficha técnica e estoque inicial (`V2`).

## Variáveis de ambiente (produção)
| Variável | Exemplo |
|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://HOST/DB?sslmode=require` |
| `SPRING_DATASOURCE_USERNAME` | usuário do banco |
| `SPRING_DATASOURCE_PASSWORD` | senha do banco |
| `JWT_SECRET` | string aleatória com 32+ caracteres |
| `CORS_ALLOWED_ORIGINS` | `https://seu-front.vercel.app,http://localhost:4200` |

## Deploy
- **Banco:** Neon (PostgreSQL). Copie host, banco, usuário e senha para montar a URL JDBC acima.
- **Back:** Render → New Web Service → repositório → Runtime **Docker** (usa o `Dockerfile`) → variáveis acima. Health check: `/api/health`.
- **Front:** Vercel/Netlify com `ng build` apontando para a URL do back em `environment.prod.ts`.

## Estrutura
`controller/` · `service/` · `repository/` · `model/` · `dto/` · `config/` · `security/` · `exception/` · `db/migration/`
