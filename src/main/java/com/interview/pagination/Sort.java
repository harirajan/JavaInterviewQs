package com.interview.pagination;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class Sort implements Iterable<Sort.Order> {
    
    private static final Sort UNSORTED = new Sort(Collections.emptyList());
    
    private final List<Order> orders;
    
    private Sort(List<Order> orders) {
        this.orders = Collections.unmodifiableList(orders);
    }
    
    public static Sort by(String... properties) {
        return by(Direction.ASC, properties);
    }
    
    public static Sort by(Direction direction, String... properties) {
        List<Order> orders = Arrays.stream(properties)
            .map(property -> new Order(direction, property))
            .collect(Collectors.toList());
        return new Sort(orders);
    }
    
    public static Sort by(List<Order> orders) {
        return new Sort(new ArrayList<>(orders));
    }
    
    public static Sort by(Order... orders) {
        return new Sort(Arrays.asList(orders));
    }
    
    public static Sort unsorted() {
        return UNSORTED;
    }
    
    public Sort and(Sort sort) {
        List<Order> combinedOrders = new ArrayList<>(this.orders);
        combinedOrders.addAll(sort.orders);
        return new Sort(combinedOrders);
    }
    
    public Sort ascending() {
        return by(Direction.ASC, getPropertyNames());
    }
    
    public Sort descending() {
        return by(Direction.DESC, getPropertyNames());
    }
    
    private String[] getPropertyNames() {
        return orders.stream()
            .map(Order::getProperty)
            .toArray(String[]::new);
    }
    
    public boolean isSorted() {
        return !orders.isEmpty();
    }
    
    public boolean isUnsorted() {
        return orders.isEmpty();
    }
    
    @Override
    public Iterator<Order> iterator() {
        return orders.iterator();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Sort sort = (Sort) obj;
        return Objects.equals(orders, sort.orders);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(orders);
    }
    
    @Override
    public String toString() {
        return orders.isEmpty() ? "UNSORTED" : 
               orders.stream()
                   .map(Order::toString)
                   .collect(Collectors.joining(", "));
    }
    
    public enum Direction {
        ASC, DESC;
        
        public boolean isAscending() {
            return this == ASC;
        }
        
        public boolean isDescending() {
            return this == DESC;
        }
    }
    
    public static final class Order {
        private final Direction direction;
        private final String property;
        
        public Order(Direction direction, String property) {
            if (direction == null) {
                throw new IllegalArgumentException("Direction must not be null");
            }
            if (property == null || property.trim().isEmpty()) {
                throw new IllegalArgumentException("Property must not be null or empty");
            }
            
            this.direction = direction;
            this.property = property.trim();
        }
        
        public static Order asc(String property) {
            return new Order(Direction.ASC, property);
        }
        
        public static Order desc(String property) {
            return new Order(Direction.DESC, property);
        }
        
        public Direction getDirection() {
            return direction;
        }
        
        public String getProperty() {
            return property;
        }
        
        public boolean isAscending() {
            return direction.isAscending();
        }
        
        public boolean isDescending() {
            return direction.isDescending();
        }
        
        public Order with(Direction direction) {
            return new Order(direction, property);
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            
            Order order = (Order) obj;
            return direction == order.direction &&
                   Objects.equals(property, order.property);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(direction, property);
        }
        
        @Override
        public String toString() {
            return String.format("%s: %s", property, direction);
        }
    }
}
