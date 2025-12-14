package com.tcs.service;

import java.util.*;
import com.tcs.entity.Student;
import com.tcs.exception.StudentNotFoundException;

public interface StudentService {
	
	Student addStudent(Student student);
	List<Student> getAllStudent();
	Student findStudentById(Long studentId) throws StudentNotFoundException;
	void deleteStudent(long studentId);
	Optional<Student> updateStudentDetails(long studentId, Student student) throws StudentNotFoundException;
	
	
	

}
