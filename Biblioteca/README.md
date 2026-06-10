# ALEXANDRIA — Biblioteca

Sistema de biblioteca completo: **Spring Boot (MVC)** com persistência em **MySQL**,
**API REST** (livros e comentários), páginas **Thymeleaf** e um **Web-client** separado
em HTML/CSS/JS que consome a API.

## Estrutura

```
AlexandriaTeste/
├── Biblioteca/                 ← backend Spring Boot (este projeto)
│   └── src/main/
│       ├── java/com/alexandria/biblioteca/
│       │   ├── BibliotecaApplication.java
│       │   ├── model/          Livro, Comentario (entidades JPA, relação 1:N)
│       │   ├── repository/     LivroRepository, ComentarioRepository
│       │   ├── service/        LivroService, ComentarioService (CRUD)
│       │   └── controller/     *RestController (API) + LivroWebController (Thymeleaf)
│       └── resources/
│           ├── application.properties
│           ├── data.sql        3 livros de exemplo
│           └── templates/      lista.html, form.html
└── Web-client/                 ← frontend separado (index.html, app.js, style.css)
```

## Pré-requisitos

- Java 21
- MySQL rodando em `localhost:3306`
- Maven 3.9+ **(opcional)** — o projeto já inclui o **Maven Wrapper** (`mvnw`/`mvnw.cmd`),
  que baixa o Maven automaticamente. Use `./mvnw` (Linux/Mac) ou `mvnw.cmd` (Windows).

## Configurar o MySQL

A URL usa `createDatabaseIfNotExist=true`, então o schema `biblioteca` é criado
automaticamente. Ajuste usuário e senha em `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=SUA_SENHA
```

## Rodar o backend

```bash
cd Biblioteca
mvnw.cmd spring-boot:run      # Windows
./mvnw spring-boot:run        # Linux/Mac (ou 'mvn spring-boot:run' se tiver Maven instalado)
```

Sobe em `http://localhost:8080`. Ao subir, o Hibernate cria/atualiza as tabelas
`livro` e `comentario` (`ddl-auto=update`) e o `data.sql` insere 3 livros de exemplo.

## Interfaces disponíveis

| Interface | URL | Descrição |
|-----------|-----|-----------|
| Páginas Thymeleaf | `http://localhost:8080/livros` | CRUD de livros pela própria aplicação |
| Web-client | abrir `Web-client/index.html` (via http) | Front separado consumindo a API REST |

> Para o Web-client, sirva a pasta por HTTP (ex.: `npx serve Web-client` ou a extensão
> Live Server do VS Code) para evitar problemas de CORS. A API já libera CORS via `@CrossOrigin`.

## API REST

### Livros — `/api/livro`

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/livro` | Lista todos os livros |
| GET | `/api/livro/{id}` | Obtém um livro pelo ID |
| POST | `/api/livro` | Cria um livro |
| PUT | `/api/livro/{id}` | Atualiza um livro |
| DELETE | `/api/livro/{id}` | Remove um livro |

Exemplo de corpo (POST/PUT):

```json
{
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "anoLancamento": 1899,
  "sinopse": "Bentinho e o ciúme por Capitu.",
  "numeroPaginas": 256,
  "quantidadeDisponivel": 5
}
```

### Comentários — `/api/comentario`

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/comentario/livro/{id}` | Lista os comentários de um livro |
| POST | `/api/comentario` | Cria um comentário (precisa de `livro.id`) |
| PUT | `/api/comentario/{id}` | Atualiza um comentário |
| DELETE | `/api/comentario/{id}` | Remove um comentário |

Exemplo de corpo (POST):

```json
{
  "texto": "Leitura excelente.",
  "autor": "Maria",
  "livro": { "id": 1 }
}
```

## Modelo de dados

```
livro (1) ──────< (N) comentario
  id                    id
  titulo                texto
  autor                 autor
  ano_lancamento        livro_id  (FK -> livro.id)
  sinopse
  numero_paginas
  quantidade_disponivel
```

## Como testar de ponta a ponta

1. MySQL no ar e credenciais ajustadas no `application.properties`.
2. `mvn spring-boot:run` → confirmar porta 8080 e criação das tabelas no console (`show-sql`).
3. **API** (Postman/navegador): ciclo POST → GET → GET/{id} → PUT → DELETE em `/api/livro` e `/api/comentario`.
4. **Thymeleaf**: abrir `http://localhost:8080/livros` e cadastrar/listar/editar/excluir.
5. **Web-client**: servir e abrir `Web-client/index.html`, validar consumo da API (checar CORS no console do navegador).
```
