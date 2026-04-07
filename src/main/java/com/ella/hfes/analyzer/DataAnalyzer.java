package com.ella.hfes.analyzer;

import com.ella.hfes.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Analyzes employee data using imperative loops.
 *
 * CODE REVIEW TASK: Refactor all methods to use the Java Streams API.
 *
 * Each method currently uses traditional for loops, if statements, and manual
 * collection building. They should be rewritten to use Stream operations like
 * .filter(), .map(), .collect(), .max(), .average(), .distinct(), etc.
 *
 * The output/behavior of each method must remain exactly the same.
 */
public class DataAnalyzer {

    /**
     * Returns a list of all active employees.
     *
     * Should use: .stream().filter().collect()
     */
    public List<Employee> filterActiveEmployees(List<Employee> employees) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.isActive()) {
                result.add(emp);
            }
        }
        return result;
    }

    /**
     * Returns a list of email addresses for all employees.
     *
     * Should use: .stream().map().collect()
     */
    public List<String> getEmployeeEmails(List<Employee> employees) {
        List<String> emails = new ArrayList<>();
        for (Employee emp : employees) {
            emails.add(emp.getEmail());
        }
        return emails;
    }

    /**
     * Groups employees by their department.
     *
     * Should use: .stream().collect(Collectors.groupingBy())
     */
    public Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        Map<String, List<Employee>> groups = new HashMap<>();
        for (Employee emp : employees) {
            String dept = emp.getDepartment();
            if (!groups.containsKey(dept)) {
                groups.put(dept, new ArrayList<>());
            }
            groups.get(dept).add(emp);
        }
        return groups;
    }

    /**
     * Finds the employee with the highest salary.
     * Returns empty Optional if the list is empty.
     *
     * Should use: .stream().max(Comparator.comparingDouble())
     */
    public Optional<Employee> findTopEarner(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return Optional.empty();
        }
        Employee topEarner = null;
        double maxSalary = Double.MIN_VALUE;
        for (Employee emp : employees) {
            if (emp.getSalary() > maxSalary) {
                maxSalary = emp.getSalary();
                topEarner = emp;
            }
        }
        return Optional.ofNullable(topEarner);
    }

    /**
     * Calculates the average age of all employees.
     * Returns 0.0 if the list is empty.
     *
     * Should use: .stream().mapToInt().average()
     */
    public double calculateAverageAge(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return 0.0;
        }
        int totalAge = 0;
        int count = 0;
        for (Employee emp : employees) {
            totalAge += emp.getAge();
            count++;
        }
        return (double) totalAge / count;
    }

    /**
     * Returns a list of unique last names across all employees.
     *
     * Should use: .stream().map().distinct().collect()
     */
    public List<String> getUniqueLastNames(List<Employee> employees) {
        Set<String> seen = new HashSet<>();
        List<String> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (!seen.contains(emp.getLastName())) {
                seen.add(emp.getLastName());
                result.add(emp.getLastName());
            }
        }
        return result;
    }

    /**
     * Returns a list of employees in a given department sorted by salary (descending).
     *
     * Should use: .stream().filter().sorted().collect()
     */
    public List<Employee> getTopEarnersByDepartment(List<Employee> employees, String department) {
        List<Employee> deptEmployees = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getDepartment().equals(department)) {
                deptEmployees.add(emp);
            }
        }
        // Bubble sort — yikes
        for (int i = 0; i < deptEmployees.size(); i++) {
            for (int j = 0; j < deptEmployees.size() - i - 1; j++) {
                if (deptEmployees.get(j).getSalary() < deptEmployees.get(j + 1).getSalary()) {
                    Employee temp = deptEmployees.get(j);
                    deptEmployees.set(j, deptEmployees.get(j + 1));
                    deptEmployees.set(j + 1, temp);
                }
            }
        }
        return deptEmployees;
    }

    /**
     * Returns the total salary expenditure for active employees.
     *
     * Should use: .stream().filter().mapToDouble().sum()
     */
    public double getTotalActiveSalary(List<Employee> employees) {
        double total = 0.0;
        for (Employee emp : employees) {
            if (emp.isActive()) {
                total += emp.getSalary();
            }
        }
        return total;
    }

    /**
     * Checks if any employee in the list earns above the given threshold.
     *
     * Should use: .stream().anyMatch()
     */
    public boolean hasHighEarner(List<Employee> employees, double threshold) {
        for (Employee emp : employees) {
            if (emp.getSalary() > threshold) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a comma-separated string of all employee full names.
     *
     * Should use: .stream().map().collect(Collectors.joining())
     */
    public String getAllNamesAsString(List<Employee> employees) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < employees.size(); i++) {
            sb.append(employees.get(i).getFullName());
            if (i < employees.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
