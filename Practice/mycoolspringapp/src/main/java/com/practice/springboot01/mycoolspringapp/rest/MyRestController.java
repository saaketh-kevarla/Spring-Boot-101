package com.practice.springboot01.mycoolspringapp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

    @Value("${team.name}")
    private String companyName;

    @Value("${him.name}")
    private String hisName;

    @GetMapping("/sayHello")
    public String sayHello(){
        return "Hi Wassup!";
    }

    @GetMapping("/intro")
    public String myIntro(){
        return "Hi I am "+hisName+", I wanna work at "+companyName;
    }

}
