package com.springrestapp.demo.DAO;

import com.springrestapp.demo.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // That's all the code we need.
}
