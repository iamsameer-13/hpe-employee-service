package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class EmployeeControllerTest {

    @Autowired
    private EmployeeController employeeController;

    @Autowired
    private EmployeeManager employeeManager;

    // Test 1 - Check controller loads correctly
    @Test
    public void contextLoads() {
        assertNotNull(employeeController);
    }

    // Test 2 - Check GET returns employee list
    @Test
    public void testGetAllEmployees() {
        Employees employees = employeeController.getAllEmployees();
        assertNotNull(employees);
        assertNotNull(employees.getEmployeeList());
    }

    // Test 3 - Check initial employees exist
    @Test
    public void testInitialEmployeesNotEmpty() {
        Employees employees = employeeController.getAllEmployees();
        assertFalse(employees.getEmployeeList().isEmpty());
    }

    // Test 4 - Check initial employee count is 4
    @Test
    public void testInitialEmployeeCount() {
        Employees employees = employeeController.getAllEmployees();
        assertEquals(4, employees.getEmployeeList().size());
    }

    // Test 5 - Check POST adds new employee
    @Test
    public void testAddEmployee() {
        int beforeCount = employeeController.getAllEmployees()
                .getEmployeeList().size();

        Employee newEmployee = new Employee(
                99, "Test", "User",
                "test@hpe.com", "Tester"
        );

        employeeController.addEmployee(newEmployee);

        int afterCount = employeeController.getAllEmployees()
                .getEmployeeList().size();

        assertEquals(beforeCount + 1, afterCount);
    }

    // Test 6 - Check added employee has correct data
    @Test
    public void testAddedEmployeeData() {
        Employee newEmployee = new Employee(
                100, "Jane", "Doe",
                "jane.doe@hpe.com", "Designer"
        );

        Employees result = employeeController.addEmployee(newEmployee);

        Employee added = result.getEmployeeList()
                .get(result.getEmployeeList().size() - 1);

        assertEquals("Jane", added.getFirst_name());
        assertEquals("Doe", added.getLast_name());
        assertEquals("jane.doe@hpe.com", added.getEmail());
        assertEquals("Designer", added.getTitle());
    }

    // Test 7 - Check first employee is John Smith
    @Test
    public void testFirstEmployeeIsJohn() {
        Employees employees = employeeController.getAllEmployees();
        Employee first = employees.getEmployeeList().get(0);
        assertEquals("John", first.getFirst_name());
        assertEquals("Smith", first.getLast_name());
    }

    // Test 8 - Check employee email is not null
    @Test
    public void testEmployeeEmailNotNull() {
        Employees employees = employeeController.getAllEmployees();
        for (Employee emp : employees.getEmployeeList()) {
            assertNotNull(emp.getEmail());
        }
    }
}