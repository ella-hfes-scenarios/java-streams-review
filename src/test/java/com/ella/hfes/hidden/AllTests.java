package com.ella.hfes.hidden;

import com.ella.hfes.analyzer.DataAnalyzer;
import com.ella.hfes.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Hidden grader tests — run with `mvn test -Dtest=com.ella.hfes.hidden.AllTests`
 * Tests correctness AND structural requirements (must use Streams API).
 */
class AllTests {
    private DataAnalyzer analyzer;
    private List<Employee> employees;
    private String sourceCode;

    @BeforeEach
    void setUp() throws IOException {
        analyzer = new DataAnalyzer();
        employees = List.of(
                new Employee("Alice", "Johnson", "alice@co.com", "Engineering", 95000, 30, true),
                new Employee("Bob", "Smith", "bob@co.com", "Engineering", 88000, 28, true),
                new Employee("Charlie", "Johnson", "charlie@co.com", "Marketing", 72000, 35, false),
                new Employee("Diana", "Williams", "diana@co.com", "Marketing", 78000, 32, true),
                new Employee("Eve", "Brown", "eve@co.com", "Engineering", 105000, 40, true),
                new Employee("Frank", "Davis", "frank@co.com", "Sales", 65000, 25, false)
        );

        // Read the source file for structural checks
        Path sourcePath = Path.of("src/main/java/com/ella/hfes/analyzer/DataAnalyzer.java");
        sourceCode = Files.readString(sourcePath);
    }

    // --- Structural tests: must use Streams API ---

    @Test
    @DisplayName("DataAnalyzer should use Stream API (contains .stream())")
    void structural_shouldUseStreams() {
        assertTrue(sourceCode.contains(".stream()"),
                "DataAnalyzer should use .stream() — refactor loops to stream operations");
    }

    @Test
    @DisplayName("DataAnalyzer should not contain traditional for loops")
    void structural_shouldNotContainForLoops() {
        // Remove string literals and comments first to avoid false positives
        String codeWithoutStrings = sourceCode.replaceAll("\"[^\"]*\"", "\"\"");
        String codeWithoutComments = codeWithoutStrings.replaceAll("//.*", "")
                .replaceAll("/\\*[\\s\\S]*?\\*/", "");

        // Check for traditional for loops (for (...) and for (Type x : ...) )
        // Allow a small amount for backward compat methods, but the main methods should be streams
        long forCount = codeWithoutComments.lines()
                .filter(line -> line.trim().matches("^for\\s*\\(.*"))
                .count();

        assertTrue(forCount <= 1,
                "DataAnalyzer should not contain for loops — use Stream API instead. " +
                "Found " + forCount + " for-loop statements.");
    }

    @Test
    @DisplayName("DataAnalyzer should use Collectors")
    void structural_shouldUseCollectors() {
        assertTrue(sourceCode.contains("Collectors") || sourceCode.contains("collect("),
                "DataAnalyzer should use Collectors for collecting stream results");
    }

    @Test
    @DisplayName("DataAnalyzer should use .filter() for filtering operations")
    void structural_shouldUseFilter() {
        assertTrue(sourceCode.contains(".filter("),
                "DataAnalyzer should use .filter() instead of if-statements in loops");
    }

    @Test
    @DisplayName("DataAnalyzer should use .map() for transformation operations")
    void structural_shouldUseMap() {
        assertTrue(sourceCode.contains(".map("),
                "DataAnalyzer should use .map() instead of manual list building");
    }

    // --- Correctness tests ---

    @Test
    @DisplayName("filterActiveEmployees should return correct active employees")
    void filterActive_correctness() {
        List<Employee> active = analyzer.filterActiveEmployees(employees);
        assertEquals(4, active.size());
        assertTrue(active.stream().allMatch(Employee::isActive));
        assertTrue(active.stream().anyMatch(e -> e.getFirstName().equals("Alice")));
        assertTrue(active.stream().anyMatch(e -> e.getFirstName().equals("Eve")));
    }

    @Test
    @DisplayName("filterActiveEmployees should return empty list for all-inactive input")
    void filterActive_allInactive() {
        List<Employee> allInactive = List.of(
                new Employee("X", "Y", "x@co.com", "Dept", 50000, 30, false)
        );
        List<Employee> result = analyzer.filterActiveEmployees(allInactive);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("getEmployeeEmails should preserve order")
    void getEmails_preserveOrder() {
        List<String> emails = analyzer.getEmployeeEmails(employees);
        assertEquals("alice@co.com", emails.get(0));
        assertEquals("frank@co.com", emails.get(5));
    }

    @Test
    @DisplayName("groupByDepartment should handle single-person departments")
    void groupByDept_singlePerson() {
        Map<String, List<Employee>> groups = analyzer.groupByDepartment(employees);
        assertEquals(1, groups.get("Sales").size());
        assertEquals("Frank", groups.get("Sales").get(0).getFirstName());
    }

    @Test
    @DisplayName("findTopEarner should return empty for empty list")
    void findTopEarner_emptyList() {
        Optional<Employee> top = analyzer.findTopEarner(List.of());
        assertTrue(top.isEmpty());
    }

    @Test
    @DisplayName("findTopEarner should handle single employee")
    void findTopEarner_singleEmployee() {
        List<Employee> single = List.of(
                new Employee("Solo", "Worker", "solo@co.com", "IT", 60000, 25, true)
        );
        Optional<Employee> top = analyzer.findTopEarner(single);
        assertTrue(top.isPresent());
        assertEquals("Solo", top.get().getFirstName());
    }

    @Test
    @DisplayName("calculateAverageAge should return 0.0 for empty list")
    void avgAge_emptyList() {
        assertEquals(0.0, analyzer.calculateAverageAge(List.of()));
    }

    @Test
    @DisplayName("getUniqueLastNames should deduplicate")
    void uniqueLastNames_shouldDeduplicate() {
        List<String> names = analyzer.getUniqueLastNames(employees);
        assertEquals(5, names.size()); // Johnson appears twice in input but once in output
        long johnsonCount = names.stream().filter(n -> n.equals("Johnson")).count();
        assertEquals(1, johnsonCount);
    }

    @Test
    @DisplayName("getTopEarnersByDepartment should sort by salary descending")
    void topEarnersByDept_shouldSortDescending() {
        List<Employee> engTopEarners = analyzer.getTopEarnersByDepartment(employees, "Engineering");
        assertEquals(3, engTopEarners.size());
        assertEquals("Eve", engTopEarners.get(0).getFirstName());     // 105k
        assertEquals("Alice", engTopEarners.get(1).getFirstName());   // 95k
        assertEquals("Bob", engTopEarners.get(2).getFirstName());     // 88k
    }

    @Test
    @DisplayName("getTotalActiveSalary should sum only active employees")
    void totalActiveSalary_shouldSumActiveOnly() {
        double total = analyzer.getTotalActiveSalary(employees);
        // Active: Alice(95k) + Bob(88k) + Diana(78k) + Eve(105k) = 366,000
        assertEquals(366000.0, total, 0.01);
    }

    @Test
    @DisplayName("hasHighEarner should return true when threshold is exceeded")
    void hasHighEarner_shouldReturnTrue() {
        assertTrue(analyzer.hasHighEarner(employees, 100000));   // Eve earns 105k
        assertFalse(analyzer.hasHighEarner(employees, 200000));  // Nobody earns 200k+
    }

    @Test
    @DisplayName("getAllNamesAsString should return comma-separated names")
    void allNamesAsString_shouldJoinWithComma() {
        String result = analyzer.getAllNamesAsString(employees);
        assertTrue(result.contains("Alice Johnson"));
        assertTrue(result.contains("Frank Davis"));
        assertTrue(result.contains(", "));
        assertFalse(result.endsWith(", "), "Should not end with trailing comma");
    }

    @Test
    @DisplayName("DataAnalyzer should use .distinct() or Collectors.toSet() for unique operations")
    void structural_shouldUseDistinct() {
        assertTrue(sourceCode.contains(".distinct()") ||
                   sourceCode.contains("toSet()") ||
                   sourceCode.contains("Collectors.toSet"),
                "Should use .distinct() or toSet() for unique operations");
    }
}
