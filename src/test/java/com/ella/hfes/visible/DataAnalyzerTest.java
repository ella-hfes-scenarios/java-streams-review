package com.ella.hfes.visible;

import com.ella.hfes.analyzer.DataAnalyzer;
import com.ella.hfes.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Correctness tests for DataAnalyzer — run with `mvn test`
 */
class DataAnalyzerTest {
    private DataAnalyzer analyzer;
    private List<Employee> employees;

    @BeforeEach
    void setUp() {
        analyzer = new DataAnalyzer();
        employees = List.of(
                new Employee("Alice", "Johnson", "alice@co.com", "Engineering", 95000, 30, true),
                new Employee("Bob", "Smith", "bob@co.com", "Engineering", 88000, 28, true),
                new Employee("Charlie", "Johnson", "charlie@co.com", "Marketing", 72000, 35, false),
                new Employee("Diana", "Williams", "diana@co.com", "Marketing", 78000, 32, true),
                new Employee("Eve", "Brown", "eve@co.com", "Engineering", 105000, 40, true),
                new Employee("Frank", "Davis", "frank@co.com", "Sales", 65000, 25, false)
        );
    }

    @Test
    void shouldFilterActiveEmployees() {
        List<Employee> active = analyzer.filterActiveEmployees(employees);
        assertEquals(4, active.size());
        assertTrue(active.stream().allMatch(Employee::isActive));
    }

    @Test
    void shouldGetAllEmails() {
        List<String> emails = analyzer.getEmployeeEmails(employees);
        assertEquals(6, emails.size());
        assertTrue(emails.contains("alice@co.com"));
        assertTrue(emails.contains("frank@co.com"));
    }

    @Test
    void shouldGroupByDepartment() {
        Map<String, List<Employee>> groups = analyzer.groupByDepartment(employees);
        assertEquals(3, groups.size());
        assertEquals(3, groups.get("Engineering").size());
        assertEquals(2, groups.get("Marketing").size());
        assertEquals(1, groups.get("Sales").size());
    }

    @Test
    void shouldFindTopEarner() {
        Optional<Employee> top = analyzer.findTopEarner(employees);
        assertTrue(top.isPresent());
        assertEquals("Eve", top.get().getFirstName());
        assertEquals(105000, top.get().getSalary());
    }

    @Test
    void shouldCalculateAverageAge() {
        double avg = analyzer.calculateAverageAge(employees);
        assertEquals(31.67, avg, 0.01);
    }

    @Test
    void shouldGetUniqueLastNames() {
        List<String> lastNames = analyzer.getUniqueLastNames(employees);
        assertEquals(5, lastNames.size()); // Johnson appears twice
        assertTrue(lastNames.contains("Johnson"));
        assertTrue(lastNames.contains("Smith"));
    }
}
