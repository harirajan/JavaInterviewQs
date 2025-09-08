package com.interview.pagination;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class InMemoryPaginationService<T> implements PaginationService<T> {
    
    private final List<T> data;
    
    public InMemoryPaginationService(List<T> data) {
        this.data = data != null ? data : Collections.emptyList();
    }
    
    @Override
    public PageResponse<T> findAll(Pageable pageable) {
        return findAll(data, pageable);
    }
    
    @Override
    public PageResponse<T> findAll(List<T> sourceData, Pageable pageable) {
        if (sourceData == null || sourceData.isEmpty()) {
            return PageResponse.empty(pageable);
        }
        
        List<T> sortedData = applySorting(sourceData, pageable.getSort());
        
        long totalElements = sourceData.size();
        long offset = pageable.getOffset();
        int pageSize = pageable.getPageSize();
        
        if (offset >= totalElements) {
            return new PageResponse<>(Collections.emptyList(), pageable, totalElements);
        }
        
        int startIndex = (int) offset;
        int endIndex = Math.min(startIndex + pageSize, sortedData.size());
        
        List<T> pageContent = sortedData.subList(startIndex, endIndex);
        
        return new PageResponse<>(pageContent, pageable, totalElements);
    }
    
    @Override
    public long count() {
        return data.size();
    }
    
    @Override
    public long count(List<T> sourceData) {
        return sourceData != null ? sourceData.size() : 0;
    }
    
    private List<T> applySorting(List<T> sourceData, Sort sort) {
        if (sort == null || sort.isUnsorted()) {
            return sourceData;
        }
        
        return sourceData.stream()
            .sorted(createComparator(sort))
            .collect(Collectors.toList());
    }
    
    @SuppressWarnings("unchecked")
    private Comparator<T> createComparator(Sort sort) {
        Comparator<T> comparator = null;
        
        for (Sort.Order order : sort) {
            Comparator<T> propertyComparator = createPropertyComparator(order);
            
            if (comparator == null) {
                comparator = propertyComparator;
            } else {
                comparator = comparator.thenComparing(propertyComparator);
            }
        }
        
        return comparator != null ? comparator : (o1, o2) -> 0;
    }
    
    @SuppressWarnings("unchecked")
    private Comparator<T> createPropertyComparator(Sort.Order order) {
        return (o1, o2) -> {
            try {
                Comparable<Object> value1 = getPropertyValue(o1, order.getProperty());
                Comparable<Object> value2 = getPropertyValue(o2, order.getProperty());
                
                if (value1 == null && value2 == null) return 0;
                if (value1 == null) return order.isAscending() ? -1 : 1;
                if (value2 == null) return order.isAscending() ? 1 : -1;
                
                int result = value1.compareTo(value2);
                return order.isAscending() ? result : -result;
                
            } catch (Exception e) {
                return 0;
            }
        };
    }
    
    @SuppressWarnings("unchecked")
    private Comparable<Object> getPropertyValue(T object, String propertyName) {
        try {
            String methodName = "get" + propertyName.substring(0, 1).toUpperCase() + propertyName.substring(1);
            Object value = object.getClass().getMethod(methodName).invoke(object);
            return (Comparable<Object>) value;
        } catch (Exception e) {
            return null;
        }
    }
}
