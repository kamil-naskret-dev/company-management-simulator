package com.kamildev.company.model.employee;

import java.time.LocalDate;

public class Manager extends Employee {
    private String managedDepartment;

    public Manager(String id, String firstName, String lastName, double salary, LocalDate hireDate, String managedDepartment) {
        super(id, firstName, lastName, salary, hireDate);
        this.managedDepartment = managedDepartment;
    }

    public String getManagedDepartment() {
        return managedDepartment;
    }

    @Override
    public double calculateMonthlySalary() {
        double managementBonusPriceRatio = 1.3;

        return this.getSalary() * managementBonusPriceRatio;
    }
}
