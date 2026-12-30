package com.practice.hailspring.jpa.employeedemo.service;


import com.practice.hailspring.jpa.employeedemo.entity.Employee;
import java.util.List;

public interface EmployeeService {

        List<Employee> findAll();

        Employee findById(int theId);

        Employee save(Employee theEmployee);

        void deleteById(int theId);

}
