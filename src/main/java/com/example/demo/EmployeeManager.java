package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class EmployeeManager {

    private static Employees employees = new Employees();

    static {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(1, "John", "Smith", "john.smith@hpe.com", "Software Engineer"));
        employeeList.add(new Employee(2, "Sarah", "Johnson", "sarah.johnson@hpe.com", "Product Manager"));
        employeeList.add(new Employee(3, "David", "Williams", "david.williams@hpe.com", "Data Analyst"));
        employeeList.add(new Employee(4, "Emily", "Brown", "emily.brown@hpe.com", "DevOps Engineer"));
        employees.setEmployeeList(employeeList);
    }

    public Employees getAllEmployees() {
        return employees;
    }

    // NEW for Task 3
    public Employees addEmployee(Employee employee) {
        employees.getEmployeeList().add(employee);
        return employees;
    }
}