# HoseID

Sistema web de identificação de mangueiras hidráulicas para plataformas elevatórias JLG e Genie, desenvolvido como Projeto Integrador do curso de Análise e Desenvolvimento de Sistemas.

A partir do diâmetro interno da mangueira (em milímetros), o sistema retorna a bitola correspondente no padrão SAE J517 / ISO 1436 (ex.: 3/8", 1/2").

## Stack

- Java 17
- Spring Boot 3.2 (Web, Data JPA, Thymeleaf)
- PostgreSQL
- Lombok

## Como rodar localmente

1. Crie um banco PostgreSQL chamado `hose_db`.
2. Ajuste usuário/senha em `src/main/resources/application.properties`.
3. Rode:

   ```bash
   ./mvnw spring-boot:run
   ```

4. Acesse http://localhost:8080

## Estrutura

```
src/main/java/com/hoseapp/
├── HoseAppApplication.java     # classe principal Spring Boot
├── model/                      # entidades JPA (HoseSize, SearchLog) e DTO (SearchResult)
├── repository/                 # Spring Data JPA repositories
├── service/                    # regras de negócio (busca exata + fallback por proximidade)
└── controller/                 # rotas MVC e endpoint REST (/api/search)

src/main/resources/
├── application.properties
├── data.sql                    # cria as tabelas e popula as 11 bitolas SAE J517 e 12 máquinas JLG/Genie
├── templates/index.html        # Thymeleaf
└── static/css/app.css
```

## Endpoints

- `GET /` — página inicial com a tabela de referência de bitolas
- `GET /search?mm=9.5` — busca a bitola por diâmetro interno (via formulário)
- `GET /api/search?mm=9.5` — mesma busca, retorno em JSON

## Projeto acadêmico

Autor: Pedro Henrique Leite Delgado
Orientador(a): Ingrid Batista Conceição
Curso de Graduação Tecnológica em Análise e Desenvolvimento de Sistemas — 2026
