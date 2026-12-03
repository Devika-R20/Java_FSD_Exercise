package com.Employe.Mangement.Service;

import com.Employee.Eanagement.model.Employee;
import com.Employe.mployee.management.model.EmployeeRepository;
import com.employee.management.DTO.EmployeeRequest;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add Employee
    public Employee addEmployee(EmployeeRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        Employee employee = new Employee();

        copyDetails(employee, request);

        return repository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {

        return repository.findAll();
    }

    // Get Employee By ID
    public Employee getEmployeeById(String id) {

        return repository.findById(id)
            .orElseThrow(() ->
                new NoSuchElementException(
                    "Employee not found with ID: " + id
                )
            );
    }

    // Update Employee
    public Employee updateEmployee(
            String id, EmployeeRequest request) {

        Employee employee = getEmployeeById(id);

        if (!employee.getEmail().equalsIgnoreCase(request.getEmail())
                && repository.existsByEmail(request.getEmail())) {

            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        copyDetails(employee, request);

        return repository.save(employee);
    }

    // Delete Employee
    public void deleteEmployee(String id) {

        Employee employee = getEmployeeById(id);

        repository.delete(employee);
    }

    // Search Employee By Department
    public List<Employee> getByDepartment(String department) {

        return repository.findByDepartmentIgnoreCase(department);
    }

    // Copy Employee Details
    private void copyDetails(
            Employee employee, EmployeeRequest request) {

        employee.setFullName(request.getFullName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
    }
}
