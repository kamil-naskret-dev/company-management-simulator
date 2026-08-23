package com.kamildev.company.model.company;

import com.kamildev.company.model.employee.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Company {
    private String id;
    private String name;
    private double budget;
    private LocalDate currentDate;
    private List<Employee> employees;
    private List<Object> projects;
    private List<Object> departments;

    public Company(String id, String name, double budget) {
        this.id = id;
        this.name = name;
        this.budget = budget;
        this.currentDate = LocalDate.now();
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(String id) {
        employees.removeIf(e -> e.getId().equals(id));
    }

    public Employee findEmployee(String id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void changeBudget(double amount) {
        this.budget += amount;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getBudget() { return budget; }
    public LocalDate getCurrentDate() { return currentDate; }
    public List<Employee> getEmployees() { return employees; }
}
