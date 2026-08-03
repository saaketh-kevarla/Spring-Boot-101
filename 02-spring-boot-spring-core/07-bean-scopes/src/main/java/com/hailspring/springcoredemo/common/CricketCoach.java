package com.hailspring.springcoredemo.common;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//this marks the class as spring bean and makes it available for the Dependency Injection
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)

public class CricketCoach implements Coach{

    public CricketCoach(){
        System.out.println("In constructor: "+getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Practise fast bowling for 15 mins.";
    }
}
