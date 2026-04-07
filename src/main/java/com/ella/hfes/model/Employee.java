package com.ella.hfes.model;

/**
 * Represents an employee in the company.
 */
public class Employee {
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String department;
    private final double salary;
    private final int age;
    private final boolean active;

    public Employee(String firstName, String lastName, String email,
                    String department, double salary, int age, boolean active) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.active = active;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public int getAge() { return age; }
    public boolean isActive() { return active; }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + getFullName() + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", active=" + active +
                '}';
    }
}
