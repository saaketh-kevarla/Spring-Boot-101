package com.practice.springboot01.mycoolspringapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

    @GetMapping("test")
    public String sayHi(){
        return "Astala Vistaa";
    }


}
