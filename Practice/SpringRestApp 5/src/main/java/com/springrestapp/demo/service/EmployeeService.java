package com.springrestapp.demo.service;

import com.springrestapp.demo.Entity.Employee;
import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void deleteByID(int theId);
}
