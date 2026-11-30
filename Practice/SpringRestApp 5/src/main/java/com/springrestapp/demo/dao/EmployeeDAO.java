package com.springrestapp.demo.dao;

import com.springrestapp.demo.Entity.Employee;
import java.util.List;

public interface EmployeeDAO {

    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void deleteByID(int theId);


}
