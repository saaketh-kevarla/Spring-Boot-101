package com.hailspring.cruddemo.dao;

import com.hailspring.cruddemo.entity.Employee;

import java.util.List;

public class EmployeeDAOJpaImpl implements EmployeeDAO {

    @Override
    public List<Employee> findAll() {
        return List.of();
    }
}
