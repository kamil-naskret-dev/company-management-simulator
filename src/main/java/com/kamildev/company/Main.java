package com.kamildev.company;

import com.kamildev.company.model.company.Company;
import com.kamildev.company.model.employee.Developer;
import com.kamildev.company.model.employee.Employee;
import com.kamildev.company.model.employee.EmployeeLevel;
import com.kamildev.company.model.employee.Manager;
import com.kamildev.company.model.employee.Tester;
import com.kamildev.company.service.EmployeeService;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Company Management Simulator!");
        System.out.println();

        Company company = new Company("1", "TechCorp", 300_000);

        Developer dev = new Developer("e1", "Jan", "Kowalski", 15_000, LocalDate.of(2024, 3, 1),
                List.of("Java", "Kotlin"), EmployeeLevel.SENIOR);
        dev.addSkill("Java");
        dev.addSkill("Spring");

        Tester tester = new Tester("e2", "Anna", "Nowak", 8_000, LocalDate.of(2025, 1, 15),
                List.of("Selenium", "TestNG"), true);
        tester.addSkill("Selenium");
        tester.addSkill("TestNG");

        Manager manager = new Manager("e3", "Piotr", "Zając", 12_000, LocalDate.of(2023, 6, 1),
                "Engineering");
        manager.addSkill("Agile");
        manager.addSkill("JIRA");

        company.addEmployee(dev);
        company.addEmployee(tester);
        company.addEmployee(manager);

        System.out.println("=== Company: " + company.getName() + " ===");
        System.out.println("Budget:    " + company.getBudget() + " zł");
        System.out.println("Date:      " + company.getCurrentDate());
        System.out.println("Employees: " + company.getEmployees().size());
        System.out.println();
        System.out.println("--- Employees ---");

        for (Employee e : company.getEmployees()) {
            if (e instanceof Developer d) {
                System.out.println("[DEVELOPER] " + d.getFullName()
                        + " | " + d.getLevel()
                        + " | Salary: " + d.getSalary()
                        + " → Monthly: " + d.calculateMonthlySalary() + " zł");
                System.out.println("  Skills:    " + d.getSkills());
                System.out.println("  Languages: " + d.getProgrammingLanguages());

            } else if (e instanceof Tester t) {
                System.out.println("[TESTER] " + t.getFullName()
                        + " | Automation: " + (t.isAutomationExperience() ? "YES" : "NO")
                        + " | Salary: " + t.getSalary()
                        + " → Monthly: " + t.calculateMonthlySalary() + " zł");
                System.out.println("  Skills: " + t.getSkills());

            } else if (e instanceof Manager m) {
                System.out.println("[MANAGER] " + m.getFullName()
                        + " | Dept: " + m.getManagedDepartment()
                        + " | Salary: " + m.getSalary()
                        + " → Monthly: " + m.calculateMonthlySalary() + " zł");
                System.out.println("  Skills: " + m.getSkills());
            }
            System.out.println();
        }

        EmployeeService employeeService = new EmployeeService(company);

        employeeService.hireEmployee(dev);
        employeeService.hireEmployee(tester);

        employeeService.hireEmployee(dev);


//        Employee found = employeeService.findEmployeeById("e1");
//        System.out.println("Found: " + found.getFullName());
//
//        employeeService.changeSalary("e1", 17_000);
//        System.out.println("New salary: " + found.getSalary());
//
//        employeeService.fireEmployee("e1");
//        System.out.println("Status: " + found.getStatus());
//
//
//        employeeService.fireEmployee("e1");

    }
}
