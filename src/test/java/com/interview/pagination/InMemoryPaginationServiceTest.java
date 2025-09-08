package com.interview.pagination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InMemoryPaginationServiceTest {
    
    private List<Employee> employees;
    private InMemoryPaginationService<Employee> service;
    
    @BeforeEach
    void setUp() {
        employees = Arrays.asList(
            new Employee(1L, "John", "Doe", "john@test.com", "IT", 50000.0, LocalDate.of(2020, 1, 1)),
            new Employee(2L, "Jane", "Smith", "jane@test.com", "HR", 60000.0, LocalDate.of(2019, 1, 1)),
            new Employee(3L, "Bob", "Johnson", "bob@test.com", "IT", 55000.0, LocalDate.of(2021, 1, 1))
        );
        service = new InMemoryPaginationService<>(employees);
    }
    
    @Test
    void shouldPaginateCorrectly() {
        PageRequest pageRequest = PageRequest.of(0, 2);
        PageResponse<Employee> page = service.findAll(pageRequest);
        
        assertEquals(2, page.getNumberOfElements());
        assertEquals(3, page.getTotalElements());
        assertEquals(2, page.getTotalPages());
        assertTrue(page.hasNext());
        assertFalse(page.hasPrevious());
    }
    
    @Test
    void shouldSortByProperty() {
        Sort sort = Sort.by(Sort.Direction.DESC, "salary");
        PageRequest pageRequest = PageRequest.of(0, 3, sort);
        PageResponse<Employee> page = service.findAll(pageRequest);
        
        List<Employee> content = page.getContent();
        assertEquals("Jane", content.get(0).getFirstName());
        assertEquals("Bob", content.get(1).getFirstName());
        assertEquals("John", content.get(2).getFirstName());
    }
    
    @Test
    void shouldHandleEmptyData() {
        InMemoryPaginationService<Employee> emptyService = new InMemoryPaginationService<>(Collections.emptyList());
        PageRequest pageRequest = PageRequest.of(0, 10);
        PageResponse<Employee> page = emptyService.findAll(pageRequest);
        
        assertFalse(page.hasContent());
        assertEquals(0, page.getTotalElements());
    }
    
    @Test
    void shouldHandlePageBeyondData() {
        PageRequest pageRequest = PageRequest.of(10, 5);
        PageResponse<Employee> page = service.findAll(pageRequest);
        
        assertFalse(page.hasContent());
        assertEquals(3, page.getTotalElements());
    }
    
    @Test
    void shouldCountCorrectly() {
        assertEquals(3, service.count());
        assertEquals(0, service.count(Collections.emptyList()));
        assertEquals(2, service.count(employees.subList(0, 2)));
    }
}
