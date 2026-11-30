package com.springrestapp.demo.rest;

import com.springrestapp.demo.Entity.Employee;
import com.springrestapp.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class MyRestController {

    private EmployeeService employeeService;
    private JsonMapper jsonMapper;

    public MyRestController(EmployeeService employeeService, JsonMapper jsonMapper){
        this.employeeService = employeeService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee findById(@PathVariable int employeeId){
        return employeeService.findById(employeeId);
    }


    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee){
        //Set the Id to 0, incase if the id was given in the json

        employee.setId(0);

        Employee dbEmployee = employeeService.save(employee);
        return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee){
        Employee dbEmployee = employeeService.save(employee);

        return dbEmployee;
    }

    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> paypatchload){
        Employee tempEmployee = employeeService.findById(employeeId);

        if(tempEmployee == null){
            throw new RuntimeException("Employee Id not found - "+employeeId);
        }

        if(paypatchload.containsKey(employeeId)){
            throw new RuntimeException("Id is not allowed in Request Body - "+employeeId);
        }

        // We are overriding the existing object with the request body patchload
        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee,paypatchload);
        Employee dbEmployee = employeeService.save(patchedEmployee);

        return dbEmployee;
    }



    @DeleteMapping("/employees/{employeeId}")
    public void deleteByID(@PathVariable int employeeId){
        employeeService.deleteByID(employeeId);
    }

}
