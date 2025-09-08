package com.interview.pagination;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PageResponseTest {
    
    @Test
    void shouldCreatePageResponseWithContent() {
        List<String> content = Arrays.asList("item1", "item2", "item3");
        PageRequest pageable = PageRequest.of(0, 3);
        PageResponse<String> page = new PageResponse<>(content, pageable, 10);
        
        assertEquals(3, page.getNumberOfElements());
        assertEquals(10, page.getTotalElements());
        assertEquals(4, page.getTotalPages());
        assertTrue(page.hasContent());
        assertTrue(page.isFirst());
        assertFalse(page.isLast());
        assertTrue(page.hasNext());
        assertFalse(page.hasPrevious());
    }
    
    @Test
    void shouldCreateEmptyPageResponse() {
        PageResponse<String> emptyPage = PageResponse.empty();
        
        assertFalse(emptyPage.hasContent());
        assertEquals(0, emptyPage.getNumberOfElements());
        assertEquals(0, emptyPage.getTotalElements());
        assertTrue(emptyPage.isFirst());
        assertTrue(emptyPage.isLast());
    }
    
    @Test
    void shouldCalculateLastPageCorrectly() {
        PageRequest pageable = PageRequest.of(3, 3);
        PageResponse<String> page = new PageResponse<>(Arrays.asList("item1"), pageable, 10);
        
        assertTrue(page.isLast());
        assertFalse(page.hasNext());
    }
    
    @Test
    void shouldMapContentToNewType() {
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        PageRequest pageable = PageRequest.of(0, 3);
        PageResponse<Integer> numberPage = new PageResponse<>(numbers, pageable, 3);
        
        PageResponse<String> stringPage = numberPage.map(Object::toString);
        
        assertEquals(Arrays.asList("1", "2", "3"), stringPage.getContent());
        assertEquals(3, stringPage.getTotalElements());
    }
    
    @Test
    void shouldHandleNullContent() {
        PageRequest pageable = PageRequest.of(0, 10);
        PageResponse<String> page = new PageResponse<>(null, pageable, 0);
        
        assertFalse(page.hasContent());
        assertEquals(Collections.emptyList(), page.getContent());
    }
}
