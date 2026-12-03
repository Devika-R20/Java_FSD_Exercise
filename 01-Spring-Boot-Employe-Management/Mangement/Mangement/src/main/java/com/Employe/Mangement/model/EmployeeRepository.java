
package com.employee.management.model;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface EmployeeRepository
        extends MongoRepository<Employee, String> {

    List<Employee> findByDepartmentIgnoreCase(String department);

    boolean existsByEmail(String email);
}
