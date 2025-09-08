package com.interview.pagination;

import java.util.List;

public class DatabasePaginationService<T> implements PaginationService<T> {
    
    private final DatabaseRepository<T> repository;
    
    public DatabasePaginationService(DatabaseRepository<T> repository) {
        this.repository = repository;
    }
    
    @Override
    public PageResponse<T> findAll(Pageable pageable) {
        long totalElements = repository.count();
        List<T> content = repository.findAll(pageable.getOffset(), pageable.getPageSize(), pageable.getSort());
        
        return new PageResponse<>(content, pageable, totalElements);
    }
    
    @Override
    public PageResponse<T> findAll(List<T> data, Pageable pageable) {
        throw new UnsupportedOperationException("DatabasePaginationService does not support in-memory pagination");
    }
    
    @Override
    public long count() {
        return repository.count();
    }
    
    @Override
    public long count(List<T> data) {
        throw new UnsupportedOperationException("DatabasePaginationService does not support counting in-memory data");
    }
    
    public interface DatabaseRepository<T> {
        List<T> findAll(long offset, int limit, Sort sort);
        long count();
    }
}
