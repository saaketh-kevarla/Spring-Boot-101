package com.practice.springboot01.mycoolspringapp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class BasketBallCoach implements Coach{
    @Override
    public String getDailyWorkout() {
        return "Practise 3 Pointers for 15min";
    }

}
