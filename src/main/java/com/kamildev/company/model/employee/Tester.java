package com.kamildev.company.model.employee;

import java.time.LocalDate;
import java.util.List;

public class Tester extends Employee {
    private List<String> testingTypes;
    private boolean automationExperience;

    public Tester(String id, String firstName, String lastName, double salary, LocalDate hireDate, List<String> testingTypes, boolean automationExperience) {
        super(id, firstName, lastName, salary, hireDate);
        this.testingTypes = testingTypes;
        this.automationExperience = automationExperience;
    }

    public boolean isAutomationExperience() {
        return automationExperience;
    }

    public List<String> getTestingTypes() {
        return testingTypes;
    }

    @Override
    public double calculateMonthlySalary() {
        double extraPrice = this.automationExperience ? 500 : 0;

        return this.getSalary() + extraPrice;
    }
}
