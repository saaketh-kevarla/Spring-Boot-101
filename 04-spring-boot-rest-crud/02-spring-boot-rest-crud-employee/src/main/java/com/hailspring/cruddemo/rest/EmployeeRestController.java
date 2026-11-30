package com.hailspring.cruddemo.rest;

import com.hailspring.cruddemo.dao.EmployeeDAO;
import com.hailspring.cruddemo.entity.Employee;
import com.hailspring.cruddemo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    //Service layer, field for employeeService
    private EmployeeService employeeService;

    private JsonMapper jsonMapper;

    // constructor Injection
    public EmployeeRestController(EmployeeService theEmployeeService, JsonMapper theJsonMapper){
        employeeService = theEmployeeService;
        jsonMapper = theJsonMapper;
    }

    //expose endpoint "/employees" and return a list of employees
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{EmployeeId}")
    public Employee findById(@PathVariable int EmployeeId){
        // find the Employee by ID
        Employee theEmployee = employeeService.findById(EmployeeId);

        if (theEmployee == null) {
            throw new RuntimeException("Employee id not found - " + EmployeeId);
        }

        return theEmployee;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee){
        // In case if they pass an id in JSON, set id to 0
        // this is to force a save of new item.. instead of update

        theEmployee.setId(0);
        Employee dbEmployee = employeeService.save(theEmployee);

        return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee){
        Employee dbEmployee = employeeService.save(theEmployee);

        return dbEmployee;
    }

    // add mapping for PATCH
    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> patchPayload){

        Employee tempEmployee = employeeService.findById(employeeId);

        // throw exception if null
        if(tempEmployee == null){
            throw new RuntimeException("Employee Id not found" + employeeId);
        }

        // throw exception if request body contains "id" key
        if(patchPayload.containsKey("id")){
            throw new RuntimeException("Employee Id is not allowed in request body" +employeeId);
        }

        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee,patchPayload);

        Employee dbEmployee = employeeService.save(patchedEmployee);

        return dbEmployee;
    }

    // add mapping for DELETE /employees/{employeeId} - delete Employee

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){

        Employee tempEmployee = employeeService.findById(employeeId);

        if(tempEmployee == null){
            System.out.println("Employee Id not found - " + employeeId);
        }

        employeeService.DeleteById(employeeId);

        return "Deleted Employee id - " + employeeId;
    }




}
