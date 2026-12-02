package com.tengence.example.document;

import java.util.List;
import java.util.Map;

/**
 * One document returned by the search API.
 */
public record DocumentHit(
        String id,
        Double score,
        List<Object> sort,
        Map<String, Object> source,
        Map<String, List<String>> highlight) {
}
