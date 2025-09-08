package com.interview.pagination;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class PaginationUtils {
    
    private PaginationUtils() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    public static <T> List<PageResponse<T>> getAllPages(List<T> data, int pageSize) {
        if (data == null || data.isEmpty()) {
            return List.of(PageResponse.empty());
        }
        
        int totalPages = (int) Math.ceil((double) data.size() / pageSize);
        
        return IntStream.range(0, totalPages)
            .mapToObj(pageNumber -> {
                PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
                InMemoryPaginationService<T> service = new InMemoryPaginationService<>(data);
                return service.findAll(pageRequest);
            })
            .collect(Collectors.toList());
    }
    
    public static <T> PageResponse<T> getPage(List<T> data, int pageNumber, int pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        InMemoryPaginationService<T> service = new InMemoryPaginationService<>(data);
        return service.findAll(pageRequest);
    }
    
    public static <T> PageResponse<T> getPage(List<T> data, int pageNumber, int pageSize, Sort sort) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, sort);
        InMemoryPaginationService<T> service = new InMemoryPaginationService<>(data);
        return service.findAll(pageRequest);
    }
    
    public static int calculateTotalPages(long totalElements, int pageSize) {
        if (pageSize <= 0) {
            throw new IllegalArgumentException("Page size must be positive");
        }
        return (int) Math.ceil((double) totalElements / pageSize);
    }
    
    public static long calculateOffset(int pageNumber, int pageSize) {
        if (pageNumber < 0) {
            throw new IllegalArgumentException("Page number must not be negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("Page size must be positive");
        }
        return (long) pageNumber * pageSize;
    }
    
    public static boolean isValidPageRequest(int pageNumber, int pageSize, long totalElements) {
        if (pageNumber < 0 || pageSize <= 0) {
            return false;
        }
        
        if (totalElements == 0) {
            return pageNumber == 0;
        }
        
        long maxPageNumber = (totalElements - 1) / pageSize;
        return pageNumber <= maxPageNumber;
    }
    
    public static <T> String formatPageInfo(PageResponse<T> page) {
        return String.format("Page %d of %d (showing %d of %d items)",
                           page.getNumber() + 1,
                           page.getTotalPages(),
                           page.getNumberOfElements(),
                           page.getTotalElements());
    }
}
