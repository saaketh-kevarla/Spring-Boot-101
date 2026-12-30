package com.hailspring.springboot.thymeleafdemo.controllers;

import com.hailspring.springboot.thymeleafdemo.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
public class StudentController {

    //Taking the list from the applications props file
    //Dependency Injection
    @Value("${countries}")
    public List<String> countries;

    @Value("${languages")
    public List<String> languages;

    @GetMapping("/showStudentForm")
    public String showForm(Model theModel){

        //create a student object
        Student theStudent = new Student();

        //add student object manually to the Model
        theModel.addAttribute("student",theStudent);

        // adding another attribute
        theModel.addAttribute("countries",countries);

        // adding another attribute to the model for languages
        theModel.addAttribute("languages", languages);

        theModel.addAttribute("os",os);

        return "student-form";
    }

    @PostMapping("/ProcessStudentForm")
    public String processForm(@ModelAttribute("student") Student theStudent){

        // logging the entered student details
        System.out.println("The student is: "+theStudent.getFirstName()+" "+theStudent.getLastName());

        return "student-confirmation";
    }


}
