package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeManager employeeManager;

    // GET - return all employees
    @GetMapping("/employees")
    public Employees getAllEmployees() {
        return employeeManager.getAllEmployees();
    }

    // POST - add a new employee
    @PostMapping("/employees")
    public Employees addEmployee(@RequestBody Employee employee) {
        return employeeManager.addEmployee(employee);
    }
}