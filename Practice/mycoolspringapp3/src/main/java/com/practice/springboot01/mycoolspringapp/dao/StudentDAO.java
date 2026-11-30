package com.practice.springboot01.mycoolspringapp.dao;

import com.practice.springboot01.mycoolspringapp.entity.Student;

public interface StudentDAO {
    public void save(Student theStudent);

    public Student findById(int id);

}
