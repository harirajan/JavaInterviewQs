package com.interview.pagination;

import java.util.List;

public interface PaginationService<T> {
    
    PageResponse<T> findAll(Pageable pageable);
    
    PageResponse<T> findAll(List<T> data, Pageable pageable);
    
    long count();
    
    long count(List<T> data);
}
