# Java Code Review: Refactor to Streams API

## Problem

The `DataAnalyzer` class processes employee data using traditional imperative loops (for loops, if statements, manual collection building). This code works correctly but is verbose, hard to read, and doesn't take advantage of Java's Streams API.

## Your Task

Refactor **every method** in `DataAnalyzer.java` to use the Java Streams API:

| Method | Current Pattern | Should Use |
|--------|----------------|-----------|
| `filterActiveEmployees()` | for loop + if | `.stream().filter().collect()` |
| `getEmployeeEmails()` | for loop + add | `.stream().map().collect()` |
| `groupByDepartment()` | for loop + manual map | `Collectors.groupingBy()` |
| `findTopEarner()` | for loop + manual max | `.stream().max()` |
| `calculateAverageAge()` | for loop + sum/count | `.mapToInt().average()` |
| `getUniqueLastNames()` | HashSet + for loop | `.map().distinct().collect()` |
| `getTopEarnersByDepartment()` | for loop + bubble sort | `.filter().sorted().collect()` |
| `getTotalActiveSalary()` | for loop + accumulator | `.filter().mapToDouble().sum()` |
| `hasHighEarner()` | for loop + early return | `.stream().anyMatch()` |
| `getAllNamesAsString()` | StringBuilder + for loop | `Collectors.joining()` |

## Project Structure

```
src/main/java/com/ella/hfes/
  model/      - Employee data class (do not modify)
  analyzer/   - DataAnalyzer (refactor target)
```

## Running Tests

```bash
mvn test -q          # Run visible tests (verify correctness)
```

## Requirements

1. **All methods must produce the same output** as the original implementation
2. **Use Streams API** — no traditional `for` loops should remain in `DataAnalyzer`
3. **Each method should be a single return statement** where possible (stream pipeline)
4. **Use appropriate Collectors** — `toList()`, `groupingBy()`, `joining()`, etc.

## Constraints

- Do not change the `Employee` class
- Do not change method signatures in `DataAnalyzer`
- All existing tests must continue to pass
- The class should have no `for` loops after refactoring
