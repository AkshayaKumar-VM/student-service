package com.tcs.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.entity.Student;
import com.tcs.exception.StudentNotFoundException;
import com.tcs.service.StudentService;

@RestController
@RequestMapping("/api/v1")
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	@PostMapping("/add-students")
	public Student addStudent(@PathVariable Student student)
	{
		return studentService.addStudent(student);
	}
	
	@GetMapping("/get-students")
	List<Student> getAllStudent()
	{
		return studentService.getAllStudent();
	}
	
	@GetMapping("/get-students/{id}")
	Student findStudentById(@PathVariable Long studentId) throws StudentNotFoundException
	{
		return studentService.findStudentById(studentId);
	}
	
	@PutMapping("/update-details/{id}")
	Optional<Student> updateStudentDetails(@PathVariable long studentId,@RequestBody  Student student) throws StudentNotFoundException
	{
		return studentService.updateStudentDetails(studentId, student);
	}
	
	@DeleteMapping("/delete-students/{id}")
	void deleteStudent(@PathVariable long studentId)
	{
		 studentService.deleteStudent(studentId);
	}
	
	
	

}
