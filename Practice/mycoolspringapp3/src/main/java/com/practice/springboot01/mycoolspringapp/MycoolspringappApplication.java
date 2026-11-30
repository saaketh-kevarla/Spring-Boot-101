package com.practice.springboot01.mycoolspringapp;

import com.practice.springboot01.mycoolspringapp.dao.StudentDAO;
import com.practice.springboot01.mycoolspringapp.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MycoolspringappApplication {

	public static void main(String[] args) {
		SpringApplication.run(MycoolspringappApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner ->{
			//createStudent(studentDAO);
			readStudent(studentDAO);
		};
	}

	public void createStudent(StudentDAO studentDAO){
		// creating a new student;
		Student s1 = new Student("Saaketh","Kevarla","saaketh@email.com");

		System.out.println("Saving the student..");
		studentDAO.save(s1);
	}

	public void readStudent(StudentDAO studentDAO){
		Student res = studentDAO.findById(1);
		System.out.println(res.getFirstname() + res.getEmail());
	}






}
