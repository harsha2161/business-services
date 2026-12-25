# Business Services

This repository contains two Spring Boot microservices built with Maven.

## Project versions

| Service | Project version | Spring Boot | Java |
| --- | --- | --- | --- |
| `auth-service` | `0.0.1-SNAPSHOT` | `4.2.0` | `25` |
| `user-service` | `0.0.1-SNAPSHOT` | `4.2.0` | `25` |

## Local infrastructure

The root `docker-compose.yml` configures:

| Component | Image version |
| --- | --- |
| PostgreSQL | `17` |
| Apache Kafka | `4.3.2` |
| Kafka UI | `latest` |

## Run infrastructure

```bash
docker compose up -d
```

PostgreSQL is exposed on host port `5433` by default, Kafka on `9092`, and Kafka UI on `8085`. The database port and password can be overridden with `DB_PORT` and `DB_PASSWORD` environment variables.
