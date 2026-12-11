 package com.training.employeemanagement.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.training.employeemanagement.model.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndEmployeeIdNot(
            String email, String employeeId);

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByMobileNumberAndEmployeeIdNot(
            String mobileNumber, String employeeId);

    List<Employee> findByDepartmentIgnoreCase(String department);

    List<Employee> findByEmploymentTypeIgnoreCase(String employmentType);
}

