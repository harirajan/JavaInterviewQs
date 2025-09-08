package com.interview.pagination;

public interface Pageable {
    
    int getPageNumber();
    
    int getPageSize();
    
    long getOffset();
    
    Sort getSort();
    
    Pageable next();
    
    Pageable previous();
    
    Pageable first();
    
    boolean hasPrevious();
}
