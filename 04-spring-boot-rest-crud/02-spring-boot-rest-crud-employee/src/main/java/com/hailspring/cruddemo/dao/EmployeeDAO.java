package com.hailspring.cruddemo.dao;

import com.hailspring.cruddemo.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    public List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void DeleteById(int theId);
}
