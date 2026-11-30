package com.hailspring.cruddemo;

import com.hailspring.cruddemo.dao.StudentDAO;
import com.hailspring.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner ->{
			//createStudent(studentDAO);
			createMultipleStudents(studentDAO);
			//readStudent(studentDAO);
			//queryForStudents(studentDAO);
			//queryForStudentsByLastName(studentDAO);
			//updateStudent(studentDAO);
			//deleteStudent(studentDAO);
			//deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		System.out.println("Deleting all students");
		int numRowsDeleted = studentDAO.deleteAll();
		System.out.println("Deleted row count :" + numRowsDeleted);
	}

	private void deleteStudent(StudentDAO studentDAO) {
		int studentId = 4;
		System.out.println("Deleting student with Id: "+studentId);
		studentDAO.delete(studentId);
	}

	private void updateStudent(StudentDAO studentDAO) {
		//retrieve the student based on the primary id
		int studentId =1;
		System.out.println("Getting student with Id: "+studentId);
		Student theStudent = studentDAO.findById(1);

		//change first name to "Scooby"
		System.out.println("Updating the student name..");
		theStudent.setFirstName("John");

		//update the student
		studentDAO.update(theStudent);

		//display the updated student
		System.out.println(theStudent);

	}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		// get a list of students by using the method
		List<Student> mystudent = studentDAO.findByLastName("Duck");
		//display the list
		for(Student s : mystudent){
			System.out.println(s);
		}
	}

	private  void queryForStudents(StudentDAO studentDAO) {
		// get a list of students
		List<Student> mystudents = studentDAO.findAll();

		// display the list of students
		for(Student s: mystudents){
			System.out.println(s);a
		}
	}

	private void createMultipleStudents(StudentDAO studentDAO) {

		//create a student object
		System.out.println("Creating a 3 student objects...");
		Student s1 = new Student("John","Doe","john@hailspring.com");
		Student s2 = new Student("Mary","Republic","mary@hailspring.com");
		Student s3 = new Student("Bonita","Applebum","bonita@hailspring.com");

		// save the student objects
		System.out.println("saving the students...");
		studentDAO.save(s1);
		studentDAO.save(s2);
		studentDAO.save(s3);
	}

	private void createStudent(StudentDAO studentDAO) {

		//create a student object
		System.out.println("Creating a new student object..");
		Student s1 = new Student("paul","Doe","paul@hailspring.com");

		// save the student object
		System.out.println("saving the student...");
		studentDAO.save(s1);

		//display the id of the object
		System.out.println("The student ID is: "+s1.getId());
	}

	private void readStudent(StudentDAO studentDAO) {
		// create a new student object
		System.out.println("Creating a new student object..");
		Student s1 = new Student("Daffy","Duck","daffy@hailspring.com");

		// save the student object
		System.out.println("saved the student..");
		studentDAO.save(s1);

		//display id of the saved student
		System.out.println("The ID of the student is "+s1.getId());

		//retrieve id of the saved student
		Student mystudent = studentDAO.findById(s1.getId());

		//display student
		System.out.println(mystudent);
	}
}
