# Tengence OpenSearch Example

A complete Spring Boot 3 application that queries **Tengence Search** through the [Tengence OpenSearch Spring Boot Starter](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter) 1.1.1. It has **33 endpoints under `/demo/documents/`**, not just a search-and-count demo.

The full integration guide is available in three languages:

- [English](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.md)
- [简体中文](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.zh-CN.md)
- [繁體中文](https://github.com/tengence-team/tengence-opensearch-spring-boot-starter/blob/main/README.zh-TW.md)

If you use the official Elasticsearch Java client instead, see the [Tengence Elasticsearch example](https://github.com/tengence-team/tengence-elasticsearch-example).

The business code uses only the official `org.opensearch.client.opensearch.OpenSearchClient`. It contains no Tengence imports: switching to Tengence Search changes only the dependency and configuration.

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
curl 'http://localhost:8080/demo/documents/count-all'
curl 'http://localhost:8080/demo/documents/search?keyword=sofa&page=1&size=10&highlight=true&facets=true'
```

`/demo/documents/count-all` returns:

```json
{"count": 15}
```

`/demo/documents/search` returns a trimmed, JSON-friendly view of the typed `SearchResponse`:

```json
{
  "documents": [
    {
      "id": "AL-SOF-101",
      "score": 4.21,
      "sort": [],
      "source": {"item_id": "AL-SOF-101", "title": {"value": "oslo linen sofa"}},
      "highlight": {"title.tokens": ["<em>sofa</em>"]}
    }
  ],
  "total": 1,
  "relation": "eq",
  "took": 0,
  "timedOut": false,
  "facets": {"by_item": {"buckets": [{"key": "AL-SOF-101", "docCount": 1}]}}
}
```

Build a runnable JAR:

```bash
mvn clean package
java -jar target/tengence-opensearch-example-1.1.1.jar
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
| `TENGENCE_OPENSEARCH_URIS` | `https://api.tengence.com/v1/search` | Tengence Search service URL; the full `/v1/search` path is required |
| `TENGENCE_OPENSEARCH_API_KEY` | required | Application API key |

## Document search API

`com.tengence.example.document` is a business layer built only with the official typed client. It shows common document-retrieval patterns; no JSON is assembled by hand. All paths are relative to the application root.

Basics:

- `GET /demo/documents/search` — bool query with optional id filters, ID-length filter, sorting, highlighting and facets
- `GET /demo/documents/all` — `match_all`

Full-text and text matching:

- `GET /demo/documents/match` — `match`
- `GET /demo/documents/phrase` — `match_phrase`
- `GET /demo/documents/phrase-prefix` — `match_phrase_prefix`
- `GET /demo/documents/autocomplete` — `prefix`
- `GET /demo/documents/typo` — `fuzzy`
- `GET /demo/documents/query-string` — `query_string`
- `GET /demo/documents/simple-query` — `simple_query_string`

Term-level:

- `GET /demo/documents/lookup/ids?ids=AL-SOF-101,AL-TBL-318` — `ids`
- `GET /demo/documents/lookup/terms?ids=AL-SOF-101,AL-TBL-318` — `terms`
- `GET /demo/documents/range?min=AL-SOF&max=AL-TBL` — keyword `range`
- `GET /demo/documents/with-title` — `exists`
- `GET /demo/documents/wildcard?pattern=halo*` — `wildcard`
- `GET /demo/documents/regexp?pattern=halo.*` — `regexp`

Compound and scoring:

- `GET /demo/documents/filter?documentId=AL-TBL-318` — `bool.filter`
- `GET /demo/documents/should?ids=AL-SOF-101,AL-TBL-318` — `bool.should` with `minimum_should_match`
- `GET /demo/documents/strict?documentId=AL-TBL-318` — `constant_score`
- `GET /demo/documents/similar?keyword=sofa` — `dis_max` over title and description
- `GET /demo/documents/boost?downrankId=AL-TBL-318` — `boosting` with a down-ranked document
- `GET /demo/documents/recommend?keyword=sofa` — `function_score` with `random_score`
- `GET /demo/documents/script-filter?minIdLength=10` — script query on `item_id` length

Pagination, source and presentation:

- `GET /demo/documents/page?page=1&size=10` — `from` and `size`
- `GET /demo/documents/empty` — `size: 0`
- `GET /demo/documents/total?exact=true` — `track_total_hits`
- `GET /demo/documents/next?after=AL-CHR-204&field=item_id` — `search_after`
- `GET /demo/documents/highlight?keyword=sofa` — highlighting
- `GET /demo/documents/export?fields=title.value,item_id&includeSource=true` — source filtering
- `GET /demo/documents/sort?field=item_id&order=desc` — explicit sort; Rank is skipped, Rerank still runs

Aggregations and count:

- `GET /demo/documents/facets?keyword=sofa` — `terms` and `stats` aggregations
- `GET /demo/documents/filtered-facets?documentId=AL-TBL-318` — `post_filter` with unfiltered aggregations
- `GET /demo/documents/count?keyword=sofa` — count with a query
- `GET /demo/documents/count-all` — count without a query (`match_all`)

The 33 endpoints are implemented once in `DocumentSearchController` and `DocumentSearchService`; the same structure is used in the OpenSearch example.

## Limits

- The service is read-only: `_search` and `_count` only.
- `_msearch`, scroll and PIT are not exposed by the service.
- `from + size` above the service's result window is rejected; use `search_after` for deeper pages.
- `match_bool_prefix` is not included because it is not part of the covered query set.

## License

Apache License 2.0.
