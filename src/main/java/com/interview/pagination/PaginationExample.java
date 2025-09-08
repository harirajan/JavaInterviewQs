package com.interview.pagination;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class PaginationExample {
    
    public static void main(String[] args) {
        System.out.println("=== Java Pagination Implementation Examples ===\n");
        
        List<Employee> employees = createSampleEmployees();
        
        demonstrateBasicPagination(employees);
        demonstrateSortedPagination(employees);
        demonstratePaginationUtils(employees);
        demonstrateEdgeCases();
    }
    
    private static void demonstrateBasicPagination(List<Employee> employees) {
        System.out.println("1. Basic Pagination Example:");
        System.out.println("----------------------------");
        
        InMemoryPaginationService<Employee> service = new InMemoryPaginationService<>(employees);
        
        PageRequest pageRequest = PageRequest.of(0, 3);
        PageResponse<Employee> firstPage = service.findAll(pageRequest);
        
        System.out.println("First page (page 0, size 3):");
        System.out.println(PaginationUtils.formatPageInfo(firstPage));
        firstPage.getContent().forEach(System.out::println);
        
        System.out.println("\nSecond page (page 1, size 3):");
        PageResponse<Employee> secondPage = service.findAll(pageRequest.next());
        System.out.println(PaginationUtils.formatPageInfo(secondPage));
        secondPage.getContent().forEach(System.out::println);
        
        System.out.println();
    }
    
    private static void demonstrateSortedPagination(List<Employee> employees) {
        System.out.println("2. Sorted Pagination Example:");
        System.out.println("------------------------------");
        
        InMemoryPaginationService<Employee> service = new InMemoryPaginationService<>(employees);
        
        Sort sort = Sort.by(Sort.Direction.DESC, "salary").and(Sort.by("lastName"));
        PageRequest pageRequest = PageRequest.of(0, 4, sort);
        PageResponse<Employee> page = service.findAll(pageRequest);
        
        System.out.println("Employees sorted by salary (DESC) then lastName (ASC):");
        System.out.println(PaginationUtils.formatPageInfo(page));
        page.getContent().forEach(emp -> 
            System.out.printf("%-20s | $%,.2f | %s%n", 
                            emp.getFullName(), emp.getSalary(), emp.getDepartment()));
        
        System.out.println();
    }
    
    private static void demonstratePaginationUtils(List<Employee> employees) {
        System.out.println("3. Pagination Utilities Example:");
        System.out.println("---------------------------------");
        
        PageResponse<Employee> page = PaginationUtils.getPage(employees, 1, 2, 
                                                             Sort.by("firstName"));
        
        System.out.println("Using PaginationUtils.getPage():");
        System.out.println(PaginationUtils.formatPageInfo(page));
        page.getContent().forEach(System.out::println);
        
        System.out.println("\nTotal pages calculation:");
        int totalPages = PaginationUtils.calculateTotalPages(employees.size(), 3);
        System.out.printf("Total employees: %d, Page size: 3, Total pages: %d%n", 
                         employees.size(), totalPages);
        
        System.out.println();
    }
    
    private static void demonstrateEdgeCases() {
        System.out.println("4. Edge Cases:");
        System.out.println("--------------");
        
        System.out.println("Empty data pagination:");
        PageResponse<Employee> emptyPage = PaginationUtils.getPage(Arrays.asList(), 0, 5);
        System.out.println(PaginationUtils.formatPageInfo(emptyPage));
        System.out.println("Has content: " + emptyPage.hasContent());
        
        System.out.println("\nPage beyond available data:");
        List<Employee> smallList = createSampleEmployees().subList(0, 2);
        PageResponse<Employee> beyondPage = PaginationUtils.getPage(smallList, 5, 10);
        System.out.println(PaginationUtils.formatPageInfo(beyondPage));
        System.out.println("Has content: " + beyondPage.hasContent());
        
        System.out.println("\nValidation examples:");
        System.out.println("Valid page request (page 0, size 5, total 10): " + 
                         PaginationUtils.isValidPageRequest(0, 5, 10));
        System.out.println("Invalid page request (page 5, size 5, total 10): " + 
                         PaginationUtils.isValidPageRequest(5, 5, 10));
        
        System.out.println();
    }
    
    private static List<Employee> createSampleEmployees() {
        return Arrays.asList(
            new Employee(1L, "John", "Doe", "john.doe@company.com", "Engineering", 75000.0, 
                        LocalDate.of(2020, 1, 15)),
            new Employee(2L, "Jane", "Smith", "jane.smith@company.com", "Marketing", 65000.0, 
                        LocalDate.of(2019, 3, 10)),
            new Employee(3L, "Bob", "Johnson", "bob.johnson@company.com", "Engineering", 80000.0, 
                        LocalDate.of(2021, 6, 1)),
            new Employee(4L, "Alice", "Brown", "alice.brown@company.com", "HR", 60000.0, 
                        LocalDate.of(2018, 9, 20)),
            new Employee(5L, "Charlie", "Wilson", "charlie.wilson@company.com", "Engineering", 85000.0, 
                        LocalDate.of(2022, 2, 14)),
            new Employee(6L, "Diana", "Davis", "diana.davis@company.com", "Sales", 70000.0, 
                        LocalDate.of(2020, 11, 5)),
            new Employee(7L, "Eve", "Miller", "eve.miller@company.com", "Marketing", 68000.0, 
                        LocalDate.of(2021, 4, 18)),
            new Employee(8L, "Frank", "Garcia", "frank.garcia@company.com", "Engineering", 78000.0, 
                        LocalDate.of(2019, 12, 3))
        );
    }
}
