package com.tengence.example.document;

import java.util.List;
import java.util.Map;

/**
 * Business-level search result. It intentionally exposes only what a caller
 * normally needs: documents, totals, pagination and facets.
 */
public record DocumentSearchResult(
        List<DocumentHit> documents,
        long total,
        String relation,
        int took,
        boolean timedOut,
        Map<String, Object> facets) {
}
