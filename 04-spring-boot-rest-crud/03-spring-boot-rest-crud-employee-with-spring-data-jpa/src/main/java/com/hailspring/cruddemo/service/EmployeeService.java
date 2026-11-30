package com.hailspring.cruddemo.service;

import com.hailspring.cruddemo.entity.Employee;
import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void DeleteById(int theId);
}
