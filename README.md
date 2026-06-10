# Manga Reading API

## Requirements

- Java 21
- Docker
- Docker Compose

## Local middleware

MySQL 8.4 is provided by Docker Compose.

```bash
cp .env.example .env
docker compose up -d mysql
docker compose ps
```

The default connection is:

| Setting | Value |
|---|---|
| Host | `localhost` |
| Port | `3306` |
| Database | `manga_reading` |
| User | `manga_app` |
| Password | `manga_app_password` |

Override these values in `.env`. The file is excluded from Git.

Useful commands:

```bash
docker compose logs -f mysql
docker compose stop
docker compose down
```

To remove the database volume and initialize MySQL from scratch:

```bash
docker compose down -v
```

## Test

```bash
./gradlew test
```

## Lint and format

Check Kotlin code style:

```bash
./gradlew ktlintCheck
```

Format Kotlin code:

```bash
./gradlew ktlintFormat
```

Run all checks, including tests and ktlint:

```bash
./gradlew check
```
