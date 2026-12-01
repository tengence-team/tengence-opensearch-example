# Tengence OpenSearch Example

A minimal Spring Boot 3 application that queries **Tengence Search** through the [Tengence OpenSearch Spring Boot Starter](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter).

The full integration guide is available in three languages:

- [English](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.md)
- [简体中文](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.zh-CN.md)
- [繁體中文](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.zh-TW.md)

## Run

Requirements: Java 17+ and Maven.

```bash
export TENGENCE_SEARCH_API_KEY="sk-..."
mvn spring-boot:run
```

The service listens on port `8080`. If that port is occupied:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=18080
```

Query it:

```bash
curl 'http://localhost:8080/search?keyword=搜索'
```

The response is the raw OpenSearch-compatible JSON returned by Tengence Search.

Build a runnable JAR:

```bash
mvn clean package
java -jar target/tengence-opensearch-example-1.0.0.jar
```

## Configuration

`src/main/resources/application.yml`:

```yaml
server:
  port: 8080

tengence:
  opensearch:
    uris: ${TENGENCE_OPENSEARCH_URIS:https://api.tengence.com/v1/search}
    api-key: ${TENGENCE_OPENSEARCH_API_KEY}
```

| Environment variable | Default | Description |
| --- | --- | --- |
| `TENGENCE_OPENSEARCH_URIS` | `https://api.tengence.com/v1/search` | Tengence Search gateway URL |
| `TENGENCE_OPENSEARCH_API_KEY` | required | Application API key |

## What it demonstrates

- Spring Boot auto-configuration of `OpenSearchClient`.
- Bearer API key authentication.
- The fixed logical index `tengence`.
- `OpenSearchClient.generic()` to send a native OpenSearch DSL request and read the raw JSON response.

The generic API is intentional. The current gateway returns `hits.total` as a number, while `opensearch-java` 3.x expects an object for its typed `SearchResponse`. See the starter guide for details.

## License

Apache License 2.0.
