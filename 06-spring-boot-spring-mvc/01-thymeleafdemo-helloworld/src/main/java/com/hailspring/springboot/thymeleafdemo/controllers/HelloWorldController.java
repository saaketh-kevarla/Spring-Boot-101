package com.hailspring.springboot.thymeleafdemo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {

    // need a controller method to show initial HTML form

    @GetMapping("/showForm")
    public String showForm(){
        return "helloworld-form";
    }

    @RequestMapping("/processForm")
    public String processForm(){
        return "helloworld";
    }

    @RequestMapping("/processFormVersionTwo")
    public String processFormVersionTwo(HttpServletRequest httpServletRequest, Model model){
        String text = httpServletRequest.getParameter("studentName");

        // converting the data to all caps
        text = text.toUpperCase();

        // create the message
        String result = "YO! " + text;


        // add the message to the model
        model.addAttribute("message",result);

        return "helloworld";
    }

    @PostMapping("/processFormVersionThree")
    public String processFormVersionThree(@RequestParam("studentName") String text, Model model){

        // converting the data to all caps
        text = text.toUpperCase();

        // create the message
        String result = "Hey My Friend from v3! " + text;


        // add the message to the model
        model.addAttribute("message",result);

        return "helloworld";
    }

}
