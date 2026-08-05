package com.example.demo;
import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext cxt = SpringApplication.run(DemoApplication.class, args);
		Student s=cxt.getBean(Student.class);
		s.setRollNo(5);
		s.setName("John");
		s.setMarks(90);
		StudentService studentService = cxt.getBean(StudentService.class);
		studentService.saveStudentToRepo(s);
		List<Student> students = studentService.getall();
	}

}
