# Tengence OpenSearch Example

A minimal Spring Boot 3 application that queries **Tengence Search** through the [Tengence OpenSearch Spring Boot Starter](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter) 1.1.0.

The full integration guide is available in three languages:

- [English](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.md)
- [简体中文](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.zh-CN.md)
- [繁體中文](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.zh-TW.md)

## Run

Requirements: Java 17+ and Maven.

```bash
export TENGENCE_OPENSEARCH_API_KEY="sk-..."
mvn spring-boot:run
```

The service listens on port `8080`. If that port is occupied:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=18080
```

Query it:

```bash
curl 'http://localhost:8080/search?keyword=搜索'
curl 'http://localhost:8080/count?keyword=搜索'
```

`/search` returns a trimmed, JSON-friendly view of the typed `SearchResponse`:

```json
{
  "total": 96,
  "relation": "eq",
  "took": 0,
  "timed_out": false,
  "hits": []
}
```

`/count` returns:

```json
{
  "count": 96,
  "_shards": {
    "total": 16,
    "successful": 16,
    "skipped": 0,
    "failed": 0
  }
}
```

Build a runnable JAR:

```bash
mvn clean package
java -jar target/tengence-opensearch-example-1.1.0.jar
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
- Standard `client.search(request, JsonNode.class)`, including the starter's response normalization.
- Standard `client.count(request)`, emulated with `_search size=1`.

## Limits

- Only read operations are demonstrated: `_search` and `_count`.
- `_msearch` is not supported by the gateway and is not emulated.
- A count request must include a `query` or `q`; a bare `match_all` count is rejected.

See the starter guide for the complete compatibility matrix.

## License

Apache License 2.0.
