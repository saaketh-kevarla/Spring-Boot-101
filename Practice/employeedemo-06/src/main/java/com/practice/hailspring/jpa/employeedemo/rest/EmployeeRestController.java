package com.practice.hailspring.jpa.employeedemo.rest;

import com.practice.hailspring.jpa.employeedemo.entity.Employee;
import com.practice.hailspring.jpa.employeedemo.service.EmployeeService;
import com.practice.hailspring.jpa.employeedemo.service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService){
        employeeService = theEmployeeService;
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{empId}")
    public Employee getAnEmployee(@PathVariable int empId){

        Employee theEmployee = employeeService.findById(empId);

        if(theEmployee == null){
            throw new RuntimeException("The Employee Id is not found: "+empId);
        }

        return theEmployee;
    }

    @PostMapping("/employees")
    public Employee saveNewEmployee(@RequestBody Employee theEmployee){

        // need to set the Id , incase id is given in the json request body
        theEmployee.setId(0);

        Employee dbEmployee = employeeService.save(theEmployee);
        return dbEmployee;
    }


    @DeleteMapping("/employees/{empId}")
    public String deleteAnEmployee(@PathVariable int empId){
        Employee theEmployee = employeeService.findById(empId);

        if(theEmployee!=null){
            employeeService.deleteById(empId);
        }
        else{
            throw new RuntimeException("Cant find the Employee hehe: "+empId);
        }
        return "Deleted the employee -"+ empId;
    }

}
