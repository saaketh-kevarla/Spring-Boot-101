package com.practice.hailspring.jpa.employeedemo.dao;

import com.practice.hailspring.jpa.employeedemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // No more code to implement
}
