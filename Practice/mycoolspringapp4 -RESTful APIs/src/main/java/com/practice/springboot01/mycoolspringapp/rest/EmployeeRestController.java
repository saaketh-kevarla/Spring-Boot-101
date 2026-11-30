package com.practice.springboot01.mycoolspringapp.rest;

import com.practice.springboot01.mycoolspringapp.entity.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private List<Employee> theEmployees;

    @PostConstruct
    public void loadSomething(){
        theEmployees = new ArrayList<>();
        theEmployees.add(new Employee("Saaketh","Kevarla"));
        theEmployees.add(new Employee("Rithika", "Kevarla"));
    }



    @GetMapping("/employees")
    public List<Employee> getEmployees(){

        return theEmployees;
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){
        if(employeeId < 0 || employeeId > theEmployees.size()){
            throw new employeeNotFoundException("Employee Id not found - "+employeeId);
        }
        return theEmployees.get(employeeId);
    }

    @GetMapping("hello")
    ResponseEntity<String> sayhello(){
        return ResponseEntity.ok("Hello world!");
    }

    // Here we are moving the code to the Controller Advice, should handle excpetions globally
//    @ExceptionHandler
//    ResponseEntity<EmployeeErrorResponse> handleException(employeeNotFoundException exc){
//        EmployeeErrorResponse error = new EmployeeErrorResponse();
//        error.setStatus(HttpStatus.NOT_FOUND.value());
//        error.setMessage(exc.getMessage());
//        error.setTimeStamp(System.currentTimeMillis());
//
//        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
//    }


}
