package com.tengence.example;

import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.opensearch.core.SearchRequest;
import org.opensearch.client.opensearch.core.SearchResponse;
import org.opensearch.client.json.JsonData;
import org.opensearch.client.json.JsonpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tengence.opensearch.autoconfigure.OpenSearchProperties;

@Service
public class SearchService {

    @Autowired
    private OpenSearchClient client;

    /**
     * 搜索并返回原始 JSON 响应
     */
    public String search(String keyword) throws Exception {
        SearchRequest request = new SearchRequest.Builder()
                .index(OpenSearchProperties.DEFAULT_INDEX)
                .query(q -> q.match(m -> m.field("title.tokens").query(v -> v.stringValue(keyword))))
                .size(10)
                .build();

        SearchResponse<JsonData> response = client.search(request, JsonData.class);

        // 使用 JsonpMapper 序列化响应为 JSON
        JsonpMapper mapper = client._transport().jsonpMapper();
        java.io.StringWriter writer = new java.io.StringWriter();
        jakarta.json.stream.JsonGenerator generator = mapper.jsonProvider().createGenerator(writer);
        mapper.serialize(response, generator);
        generator.close();
        return writer.toString();
    }
}
