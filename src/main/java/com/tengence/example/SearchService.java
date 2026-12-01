package com.tengence.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.tengence.opensearch.autoconfigure.OpenSearchProperties;
import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.opensearch._types.FieldValue;
import org.opensearch.client.opensearch.core.CountRequest;
import org.opensearch.client.opensearch.core.CountResponse;
import org.opensearch.client.opensearch.core.SearchRequest;
import org.opensearch.client.opensearch.core.SearchResponse;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    private final OpenSearchClient client;

    public SearchService(OpenSearchClient client) {
        this.client = client;
    }

    /**
     * Uses the standard typed OpenSearch search API. The starter normalizes the
     * gateway's 1.x-style response before opensearch-java 3.x parses it.
     */
    public Map<String, Object> search(String keyword) throws IOException {
        SearchRequest request = SearchRequest.of(search -> search
                .index(OpenSearchProperties.DEFAULT_INDEX)
                .query(query -> query.match(match -> match
                        .field("title.tokens")
                        .query(FieldValue.of(keyword))))
                .from(0)
                .size(10));

        SearchResponse<JsonNode> response = client.search(request, JsonNode.class);

        List<JsonNode> hits = response.hits().hits().stream()
                .map(hit -> hit.source())
                .toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("total", response.hits().total().value());
        result.put("relation", response.hits().total().relation().jsonValue());
        result.put("took", response.took());
        result.put("timed_out", response.timedOut());
        result.put("hits", hits);
        return result;
    }

    /**
     * Uses the standard count API. The starter emulates it with a
     * {@code _search size=1} request and returns {@code hits.total}.
     */
    public Map<String, Object> count(String keyword) throws IOException {
        CountRequest request = CountRequest.of(count -> count
                .index(OpenSearchProperties.DEFAULT_INDEX)
                .query(query -> query.match(match -> match
                        .field("title.tokens")
                        .query(FieldValue.of(keyword)))));

        CountResponse response = client.count(request);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("count", response.count());
        if (response.shards() != null) {
            result.put("_shards", Map.of(
                    "total", response.shards().total(),
                    "successful", response.shards().successful(),
                    "skipped", response.shards().skipped(),
                    "failed", response.shards().failed()));
        }
        return result;
    }
}
