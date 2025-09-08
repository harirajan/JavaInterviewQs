package com.interview.pagination;

import java.time.LocalDate;
import java.util.Objects;

public class Employee {
    
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String department;
    private final Double salary;
    private final LocalDate hireDate;
    
    public Employee(Long id, String firstName, String lastName, String email, 
                   String department, Double salary, LocalDate hireDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.hireDate = hireDate;
    }
    
    public Long getId() {
        return id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public Double getSalary() {
        return salary;
    }
    
    public LocalDate getHireDate() {
        return hireDate;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Employee employee = (Employee) obj;
        return Objects.equals(id, employee.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s', email='%s', department='%s', salary=%.2f, hireDate=%s}",
                           id, getFullName(), email, department, salary, hireDate);
    }
}
