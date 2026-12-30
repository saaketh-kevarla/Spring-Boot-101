package com.hailspring.springboot_security.demo.dao;

import com.hailspring.springboot_security.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    //yup
}
