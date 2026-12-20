# Book API

Simple Book management REST API (Spring Boot + Maven, Java 21). Data is kept in memory (no database).

## Layers
| Layer | Class | Responsibility |
|---|---|---|
| Presentation | `BookController` | Receives HTTP, delegates to `BookService` only |
| Business | `BookService` / `BookServiceImpl` | Rules and validation |
| Data | `BookRepository` / `InMemoryBookRepository` | Stores books in a `List` |

Layers are connected through interfaces and constructor injection. The controller never touches the repository.

## Endpoints
| Method | Path | Result |
|---|---|---|
| GET | `/api/books` | List all books |
| POST | `/api/books` | Add a book (201). Empty title/author -> 400 |
| DELETE | `/api/books/{id}` | Delete (204). Unknown id -> 404 |

## Run with Docker
```
docker compose up --build
```
App listens on http://localhost:8080

## Run locally (Maven)
```
mvn -B package
java -jar target/book-api.jar
```

## Try it
```
curl -X POST localhost:8080/api/books -H "Content-Type: application/json" -d '{"title":"Clean Code","author":"Robert Martin","isbn":"9780132350884","publishedYear":2008}'
curl localhost:8080/api/books
curl -X DELETE localhost:8080/api/books/1
```

## CI
`.github/workflows/ci.yml` runs `mvn -B package` on every push.
