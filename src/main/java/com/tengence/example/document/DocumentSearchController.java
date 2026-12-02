package com.tengence.example.document;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Business-style document search API. Each endpoint shows one common way to
 * build an Elasticsearch query with the official Java client.
 */
@RestController
@RequestMapping(value = "/demo/documents", produces = MediaType.APPLICATION_JSON_VALUE)
public class DocumentSearchController {

    private final DocumentSearchService searchService;

    public DocumentSearchController(DocumentSearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public DocumentSearchResult search(
            @RequestParam(defaultValue = "search") String keyword,
            @RequestParam(required = false) List<String> documentIds,
            @RequestParam(required = false) String excludeDocumentId,
            @RequestParam(required = false) Integer minIdLength,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortOrder,
            @RequestParam(required = false) String secondSortField,
            @RequestParam(defaultValue = "asc") String secondSortOrder,
            @RequestParam(defaultValue = "false") boolean highlight,
            @RequestParam(defaultValue = "false") boolean facets,
            @RequestParam(required = false) Boolean trackTotalHits) throws Exception {
        return searchService.search(new DocumentSearchRequest(
                keyword, documentIds, excludeDocumentId, minIdLength, page, size,
                sortField, sortOrder, secondSortField, secondSortOrder,
                highlight, facets, trackTotalHits));
    }

    @GetMapping("/all")
    public DocumentSearchResult all() throws Exception {
        return searchService.all();
    }

    @GetMapping("/match")
    public DocumentSearchResult match(@RequestParam(defaultValue = "search") String keyword) throws Exception {
        return searchService.match(keyword);
    }

    @GetMapping("/phrase")
    public DocumentSearchResult phrase(
            @RequestParam(defaultValue = "onboarding sample") String phrase) throws Exception {
        return searchService.phrase(phrase);
    }

    @GetMapping("/phrase-prefix")
    public DocumentSearchResult phrasePrefix(
            @RequestParam(defaultValue = "tengence onbo") String phrase) throws Exception {
        return searchService.phrasePrefix(phrase);
    }

    @GetMapping("/autocomplete")
    public DocumentSearchResult autocomplete(
            @RequestParam(defaultValue = "tengence") String prefix) throws Exception {
        return searchService.autocomplete(prefix);
    }

    @GetMapping("/typo")
    public DocumentSearchResult typo(@RequestParam(defaultValue = "serch") String keyword) throws Exception {
        return searchService.typo(keyword);
    }

    @GetMapping("/lookup/ids")
    public DocumentSearchResult lookupIds(
            @RequestParam(defaultValue = "onboarding-1,onboarding-3") List<String> ids) throws Exception {
        return searchService.lookupIds(ids);
    }

    @GetMapping("/lookup/terms")
    public DocumentSearchResult lookupTerms(
            @RequestParam(defaultValue = "onboarding-1,onboarding-3") List<String> ids) throws Exception {
        return searchService.lookupTerms(ids);
    }

    @GetMapping("/range")
    public DocumentSearchResult range(
            @RequestParam(required = false) String min,
            @RequestParam(required = false) String max) throws Exception {
        return searchService.range(min, max);
    }

    @GetMapping("/with-title")
    public DocumentSearchResult withTitle() throws Exception {
        return searchService.withTitle();
    }

    @GetMapping("/wildcard")
    public DocumentSearchResult wildcard(
            @RequestParam(defaultValue = "*search*") String pattern) throws Exception {
        return searchService.wildcard(pattern);
    }

    @GetMapping("/regexp")
    public DocumentSearchResult regexp(
            @RequestParam(defaultValue = ".*search.*") String pattern) throws Exception {
        return searchService.regexp(pattern);
    }

    @GetMapping("/query-string")
    public DocumentSearchResult queryString(
            @RequestParam(defaultValue = "title.tokens:search OR description.tokens:third") String q)
            throws Exception {
        return searchService.queryString(q);
    }

    @GetMapping("/simple-query")
    public DocumentSearchResult simpleQuery(
            @RequestParam(defaultValue = "search | third") String q) throws Exception {
        return searchService.simpleQuery(q);
    }

    @GetMapping("/filter")
    public DocumentSearchResult filter(
            @RequestParam(defaultValue = "onboarding-2") String documentId,
            @RequestParam(required = false) Integer minIdLength) throws Exception {
        return searchService.filter(documentId, minIdLength);
    }

    @GetMapping("/should")
    public DocumentSearchResult should(
            @RequestParam(defaultValue = "onboarding-2,onboarding-3") List<String> ids) throws Exception {
        return searchService.should(ids);
    }

    @GetMapping("/strict")
    public DocumentSearchResult strict(
            @RequestParam(defaultValue = "onboarding-2") String documentId) throws Exception {
        return searchService.strict(documentId);
    }

    @GetMapping("/similar")
    public DocumentSearchResult similar(
            @RequestParam(defaultValue = "search") String keyword) throws Exception {
        return searchService.similar(keyword);
    }

    @GetMapping("/boost")
    public DocumentSearchResult boost(
            @RequestParam(defaultValue = "onboarding-2") String downrankId) throws Exception {
        return searchService.boost(downrankId);
    }

    @GetMapping("/recommend")
    public DocumentSearchResult recommend(
            @RequestParam(defaultValue = "search") String keyword) throws Exception {
        return searchService.recommend(keyword);
    }

    @GetMapping("/script-filter")
    public DocumentSearchResult scriptFilter(
            @RequestParam(defaultValue = "10") int minIdLength) throws Exception {
        return searchService.scriptFilter(minIdLength);
    }

    @GetMapping("/page")
    public DocumentSearchResult page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "1") int size) throws Exception {
        return searchService.page(page, size);
    }

    @GetMapping("/empty")
    public DocumentSearchResult empty() throws Exception {
        return searchService.empty();
    }

    @GetMapping("/total")
    public DocumentSearchResult total(
            @RequestParam(defaultValue = "true") boolean exact) throws Exception {
        return searchService.total(exact);
    }

    @GetMapping("/next")
    public DocumentSearchResult next(
            @RequestParam(defaultValue = "onboarding-1") String after,
            @RequestParam(defaultValue = "item_id") String field) throws Exception {
        return searchService.next(after, field);
    }

    @GetMapping("/highlight")
    public DocumentSearchResult highlight(
            @RequestParam(defaultValue = "search") String keyword) throws Exception {
        return searchService.highlight(keyword);
    }

    @GetMapping("/facets")
    public DocumentSearchResult facets(
            @RequestParam(defaultValue = "search") String keyword) throws Exception {
        return searchService.facets(keyword);
    }

    @GetMapping("/filtered-facets")
    public DocumentSearchResult filteredFacets(
            @RequestParam(defaultValue = "onboarding-2") String documentId) throws Exception {
        return searchService.filteredFacets(documentId);
    }

    @GetMapping("/export")
    public DocumentSearchResult export(
            @RequestParam(required = false) List<String> fields,
            @RequestParam(required = false) List<String> exclude,
            @RequestParam(defaultValue = "true") boolean includeSource) throws Exception {
        return searchService.export(fields, exclude, includeSource);
    }

    @GetMapping("/sort")
    public DocumentSearchResult sort(
            @RequestParam(defaultValue = "item_id") String field,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) String secondField,
            @RequestParam(defaultValue = "desc") String secondOrder) throws Exception {
        return searchService.sort(field, order, secondField, secondOrder);
    }

    @GetMapping("/count")
    public Map<String, Object> count(
            @RequestParam(defaultValue = "search") String keyword) throws Exception {
        return Map.of("count", searchService.count(keyword));
    }

    @GetMapping("/count-all")
    public Map<String, Object> countAll() throws Exception {
        return Map.of("count", searchService.countAll());
    }
}
