package com.hailspring.springcoredemo.config;

import com.hailspring.springcoredemo.common.Coach;
import com.hailspring.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic") // also can have your own spring bean id
    public Coach swimCoach(){
        return new SwimCoach();
    }
}
