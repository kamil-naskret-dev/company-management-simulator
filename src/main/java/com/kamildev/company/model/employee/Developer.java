package com.kamildev.company.model.employee;

import java.time.LocalDate;
import java.util.List;

public class Developer extends Employee {
    private List<String> programmingLanguages;
    private EmployeeLevel level;

    public Developer(String id, String firstName, String lastName, double salary, LocalDate hireDate, List<String> programmingLanguages, EmployeeLevel level) {
        super(id, firstName, lastName, salary, hireDate);
        this.programmingLanguages = programmingLanguages;
        this.level = level;
    }

    public EmployeeLevel getLevel() {
        return level;
    }

    public List<String> getProgrammingLanguages() {
        return programmingLanguages;
    }

    @Override
    public double calculateMonthlySalary() {
        double ratio = 1.0;

        if(this.level == EmployeeLevel.MID) {
            ratio = 1.1;
        }

        if(this.level == EmployeeLevel.SENIOR) {
            ratio = 1.25;
        }

        return this.getSalary() * ratio;
    }
}
