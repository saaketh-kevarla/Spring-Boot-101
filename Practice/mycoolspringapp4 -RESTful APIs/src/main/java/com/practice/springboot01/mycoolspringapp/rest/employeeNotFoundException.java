package com.practice.springboot01.mycoolspringapp.rest;

public class employeeNotFoundException extends RuntimeException {

    public employeeNotFoundException(String message) {
        super(message);
    }
}
