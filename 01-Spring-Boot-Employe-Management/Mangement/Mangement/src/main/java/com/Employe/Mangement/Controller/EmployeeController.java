
package com.Employe.Mangement.Controller;

import com.employee.management.DTO.EmployeeRequest;
import com.employee.management.model.Employee;
import com.employee.management.Service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Add Employee
    @PostMapping
    public Employee addEmployee(
            @Valid @RequestBody EmployeeRequest request) {

        return service.addEmployee(request);
    }

    // Get All Employees
    @GetMapping
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }

    // Get Employee By ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable String id) {

        return service.getEmployeeById(id);
    }

    // Update Employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable String id,
            @Valid @RequestBody EmployeeRequest request) {

        return service.updateEmployee(id, request);
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable String id) {

        service.deleteEmployee(id);

        return "Employee deleted successfully";
    }

    // Search By Department
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(
            @PathVariable String department) {

        return service.getByDepartment(department);
    }
}
