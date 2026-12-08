# Architecture

Client → Spring REST controller → Concurrent inventory store

## Local setup
```sh
mvn test
mvn spring-boot:run
```

## Container
Build with `docker build -t springboot-microservices .`.

## Limitations
In-memory inventory; single service prototype, not yet a multi-service deployment.

CI is configured; successful execution must be verified in GitHub Actions.
