package com.kamildev.company.service;

import com.kamildev.company.exception.EmployeeAlreadyExistsException;
import com.kamildev.company.exception.EmployeeNotFoundException;
import com.kamildev.company.model.company.Company;
import com.kamildev.company.model.employee.Employee;
import com.kamildev.company.model.employee.EmployeeStatus;

public class EmployeeService {
    private final Company company;

    public EmployeeService(Company company) {
        this.company = company;
    }

    public void hireEmployee(Employee employee) {
        if(employee.getFirstName() == null || employee.getFirstName().isBlank()) {
            throw new IllegalArgumentException("Employee first name cannot be empty");
        }

        if(employee.getLastName() == null || employee.getLastName().isBlank()) {
            throw new IllegalArgumentException("Employee last name cannot be empty");
        }

        Employee existingEmployee = this.company.findEmployee(employee.getId());

        if(existingEmployee != null) {
            throw new EmployeeAlreadyExistsException("Employee with given ID actually is hired in company.");
        }

        this.company.addEmployee(employee);
    }

    public void fireEmployee(String id) {
        Employee existingEmployee = this.company.findEmployee(id);

        if(existingEmployee == null) {
            throw new EmployeeNotFoundException("Employee with given ID is not hired in company.");
        }

        if(existingEmployee.getStatus() == EmployeeStatus.FIRED) {
            throw new IllegalStateException("Employee is already fired.");
        }

        existingEmployee.setStatus(EmployeeStatus.FIRED);
    }

    public Employee findEmployeeById(String id) {
        Employee employee = this.company.findEmployee(id);

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
        }

        return employee;
    }
}
