# Java Interview Questions Repository

This repository contains Java classes and examples commonly used in technical interviews.

## Project Structure

```
src/
├── main/
│   └── java/
│       └── com/
│           └── interview/
│               ├── pagination/     # Pagination implementation examples
│               ├── algorithms/     # Algorithm implementations
│               ├── datastructures/ # Data structure implementations
│               └── patterns/       # Design pattern examples
└── test/
    └── java/
        └── com/
            └── interview/
                └── ...
```

## Current Topics

### Pagination
- PageRequest and PageResponse classes
- PaginationService implementation
- Database pagination examples
- API pagination patterns

## How to Build

```bash
mvn clean compile
mvn test
```

## How to Run Examples

```bash
mvn exec:java -Dexec.mainClass="com.interview.pagination.PaginationExample"
```
