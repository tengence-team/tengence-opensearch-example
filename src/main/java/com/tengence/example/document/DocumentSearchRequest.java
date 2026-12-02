package com.tengence.example.document;

import java.util.List;

/**
 * A normal document search request used by the example API.
 */
public record DocumentSearchRequest(
        String keyword,
        List<String> documentIds,
        String excludeDocumentId,
        Integer minIdLength,
        int page,
        int size,
        String sortField,
        String sortOrder,
        String secondSortField,
        String secondSortOrder,
        boolean highlight,
        boolean facets,
        Boolean trackTotalHits) {
}
