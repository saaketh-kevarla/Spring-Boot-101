package com.hailspring.cruddemo.service;

import com.hailspring.cruddemo.dao.EmployeeRepository;
import com.hailspring.cruddemo.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepository employeeRepository;

    // constructor injection
    @Autowired
    public EmployeeServiceImpl(EmployeeRepository theEmployeeRepository){
        employeeRepository = theEmployeeRepository;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }


    @Override
    public Employee findById(int theId) {

        Optional<Employee> result = employeeRepository.findById(theId);
        Employee theEmployee = null;

        if(result.isPresent()){
            theEmployee = result.get();
        }
        else{
            throw new RuntimeException("Did not find the employee Id -" +theId);
        }
        return theEmployee;
    }


    public Employee save(Employee theEmployee) {
        return employeeRepository.save(theEmployee);
    }


    public void DeleteById(int theId) {
        employeeRepository.deleteById(theId);
    }
}
