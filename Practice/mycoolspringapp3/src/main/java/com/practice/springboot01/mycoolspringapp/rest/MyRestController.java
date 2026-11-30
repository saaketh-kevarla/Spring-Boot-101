package com.practice.springboot01.mycoolspringapp.rest;

import com.practice.springboot01.mycoolspringapp.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

    private Coach myCoach;

    @Autowired //i.e here we are using IOC and DI
    public MyRestController(@Qualifier("cricketCoach") Coach theCoach){ // constructor Injection
        myCoach = theCoach;
    }

    @GetMapping("/")
    public String welcome(){
        return "Welcome bud! back to springboot..";
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }

}
