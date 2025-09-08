package com.interview.pagination;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class PageResponse<T> implements Iterable<T> {
    
    private final List<T> content;
    private final Pageable pageable;
    private final long totalElements;
    private final boolean last;
    
    public PageResponse(List<T> content, Pageable pageable, long totalElements) {
        this.content = content != null ? Collections.unmodifiableList(content) : Collections.emptyList();
        this.pageable = pageable;
        this.totalElements = totalElements;
        this.last = calculateIsLast();
    }
    
    public static <T> PageResponse<T> empty() {
        return new PageResponse<>(Collections.emptyList(), PageRequest.of(0, 1), 0);
    }
    
    public static <T> PageResponse<T> empty(Pageable pageable) {
        return new PageResponse<>(Collections.emptyList(), pageable, 0);
    }
    
    private boolean calculateIsLast() {
        if (content.isEmpty()) {
            return true;
        }
        return (pageable.getPageNumber() + 1) * pageable.getPageSize() >= totalElements;
    }
    
    public List<T> getContent() {
        return content;
    }
    
    public int getNumber() {
        return pageable.getPageNumber();
    }
    
    public int getSize() {
        return pageable.getPageSize();
    }
    
    public int getNumberOfElements() {
        return content.size();
    }
    
    public long getTotalElements() {
        return totalElements;
    }
    
    public int getTotalPages() {
        return getSize() == 0 ? 1 : (int) Math.ceil((double) totalElements / (double) getSize());
    }
    
    public boolean hasContent() {
        return !content.isEmpty();
    }
    
    public boolean isFirst() {
        return !hasPrevious();
    }
    
    public boolean isLast() {
        return last;
    }
    
    public boolean hasNext() {
        return !isLast();
    }
    
    public boolean hasPrevious() {
        return getNumber() > 0;
    }
    
    public Pageable getPageable() {
        return pageable;
    }
    
    public Sort getSort() {
        return pageable.getSort();
    }
    
    public <U> PageResponse<U> map(Function<? super T, ? extends U> converter) {
        List<U> convertedContent = content.stream()
            .map(converter)
            .collect(Collectors.toList());
        return new PageResponse<>(convertedContent, pageable, totalElements);
    }
    
    @Override
    public Iterator<T> iterator() {
        return content.iterator();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        PageResponse<?> that = (PageResponse<?>) obj;
        return totalElements == that.totalElements &&
               last == that.last &&
               Objects.equals(content, that.content) &&
               Objects.equals(pageable, that.pageable);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(content, pageable, totalElements, last);
    }
    
    @Override
    public String toString() {
        return String.format("PageResponse{content=%d items, page=%d, size=%d, totalElements=%d, totalPages=%d}", 
                           content.size(), getNumber(), getSize(), totalElements, getTotalPages());
    }
}
