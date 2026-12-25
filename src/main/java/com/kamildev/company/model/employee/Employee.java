package com.kamildev.company.model.employee;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public abstract class Employee {
    private String id;
    private String firstName;
    private String lastName;
    private double salary;
    private LocalDate hireDate;
    private EmployeeStatus status;
    private Set<String> skills;

    public Employee(String id, String firstName, String lastName, double salary, LocalDate hireDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.hireDate = hireDate;
        this.status = EmployeeStatus.ACTIVE;
        this.skills = new HashSet<>();
    }

    public abstract double calculateMonthlySalary();

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void addSkill(String skill) {
        skills.add(skill);
    }

    public boolean hasSkill(String skill) {
        return skills.contains(skill);
    }

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }
}
