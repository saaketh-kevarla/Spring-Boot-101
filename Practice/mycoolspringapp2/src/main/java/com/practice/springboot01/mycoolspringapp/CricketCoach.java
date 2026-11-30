package com.practice.springboot01.mycoolspringapp;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    @Override
    public String getDailyWorkout() {
        return "Practice Cricket for 15mins Daily";
    }
}
