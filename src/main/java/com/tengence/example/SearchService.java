package com.tengence.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tengence.opensearch.autoconfigure.OpenSearchProperties;
import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.opensearch.generic.Body;
import org.opensearch.client.opensearch.generic.Requests;
import org.opensearch.client.opensearch.generic.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    private static final ObjectMapper JSON = new ObjectMapper();

    @Autowired
    private OpenSearchClient client;

    /**
     * 使用 OpenSearch 通用请求执行原生 DSL，返回原始 JSON。
     *
     * 当前 Tengence Search 的 OpenSearch 兼容接口返回 OpenSearch 1.x 风格的
     * hits.total（数字），opensearch-java 3.x 的强类型 SearchResponse 期望对象，
     * 因此这里使用官方 generic API，避免响应反序列化不兼容。
     */
    public String search(String keyword) throws Exception {
        Map<String, Object> body = Map.of(
                "query", Map.of("match", Map.of("title.tokens", keyword)),
                "size", 10
        );
        String json = JSON.writeValueAsString(body);

        var request = Requests.create(
                "POST",
                "/" + OpenSearchProperties.DEFAULT_INDEX + "/_search",
                List.of(),
                Map.of(),
                Body.from(json.getBytes(StandardCharsets.UTF_8), "application/json")
        );

        try (Response response = client.generic().execute(request)) {
            String responseBody = response.getBody().map(Body::bodyAsString).orElse("{}");
            if (response.getStatus() >= 400) {
                throw new IllegalStateException(
                        "Tengence Search returned HTTP " + response.getStatus() + ": " + responseBody);
            }
            return responseBody;
        }
    }
}
