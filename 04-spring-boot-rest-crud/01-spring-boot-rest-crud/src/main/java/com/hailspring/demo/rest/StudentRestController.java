package com.hailspring.demo.rest;

import com.hailspring.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> theStudents;

    //define @PostConstruct to load the student data ... only once!

    @PostConstruct             // here the @PostConstruct, it loads the data only once the bean is instantiated,and runs just after constructor and all its dependencies have been injected.
    public void loadData(){
        theStudents = new ArrayList<>();

        theStudents.add(new Student("Poornima","Patel"));
        theStudents.add(new Student("John","Smith"));
        theStudents.add(new Student("Marrie","anne"));
    }

    // Creating an endpoint -students which returns a list of students
    @GetMapping("/students")
    public List<Student> getStudents(){

        return theStudents;
    }

    //define endpoint "/students/{studentId}" - return a student at index
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId) {

        // check the studentId again along list size
        if((theStudents.size()<studentId) || (studentId < 0)){
            throw new StudentNotFoundException("Student Id not found -"+studentId);
        }
        return theStudents.get(studentId);
    }

    // Add an exception handler using @ExceptionHandler





}
