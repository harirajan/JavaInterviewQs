package com.interview.pagination;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PageRequestTest {
    
    @Test
    void shouldCreateValidPageRequest() {
        PageRequest pageRequest = PageRequest.of(0, 10);
        
        assertEquals(0, pageRequest.getPageNumber());
        assertEquals(10, pageRequest.getPageSize());
        assertEquals(0, pageRequest.getOffset());
        assertFalse(pageRequest.hasPrevious());
    }
    
    @Test
    void shouldCreatePageRequestWithSort() {
        Sort sort = Sort.by("name");
        PageRequest pageRequest = PageRequest.of(1, 5, sort);
        
        assertEquals(1, pageRequest.getPageNumber());
        assertEquals(5, pageRequest.getPageSize());
        assertEquals(5, pageRequest.getOffset());
        assertEquals(sort, pageRequest.getSort());
        assertTrue(pageRequest.hasPrevious());
    }
    
    @Test
    void shouldThrowExceptionForNegativePage() {
        assertThrows(IllegalArgumentException.class, () -> PageRequest.of(-1, 10));
    }
    
    @Test
    void shouldThrowExceptionForZeroSize() {
        assertThrows(IllegalArgumentException.class, () -> PageRequest.of(0, 0));
    }
    
    @Test
    void shouldCalculateCorrectOffset() {
        PageRequest pageRequest = PageRequest.of(3, 20);
        assertEquals(60, pageRequest.getOffset());
    }
    
    @Test
    void shouldNavigatePages() {
        PageRequest pageRequest = PageRequest.of(2, 10);
        
        Pageable next = pageRequest.next();
        assertEquals(3, next.getPageNumber());
        
        Pageable previous = pageRequest.previous();
        assertEquals(1, previous.getPageNumber());
        
        Pageable first = pageRequest.first();
        assertEquals(0, first.getPageNumber());
    }
    
    @Test
    void shouldNotGoBeforeFirstPage() {
        PageRequest firstPage = PageRequest.of(0, 10);
        Pageable previous = firstPage.previous();
        
        assertEquals(firstPage, previous);
        assertFalse(firstPage.hasPrevious());
    }
}
