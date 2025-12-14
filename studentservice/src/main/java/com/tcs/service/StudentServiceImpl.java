package com.tcs.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tcs.entity.Student;
import com.tcs.exception.StudentNotFoundException;
import com.tcs.repository.StudentRepository;


@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	StudentRepository studentRepository;  //Autowiring the repositories
	
	@Override
	public Student addStudent(Student student) {  /* adding the student details*/
		// TODO Auto-generated method stub
		
		return studentRepository.save(student);
	}

	@Override
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

	@Override
	public Student findStudentById(Long studentId) throws StudentNotFoundException {
		// TODO Auto-generated method stub
		return studentRepository.findById(studentId).orElseThrow(()->new StudentNotFoundException("Student details not found in the database"));
	}

	@Override
	public Optional<Student> updateStudentDetails(long studentId,Student student)throws StudentNotFoundException {
		// TODO Auto-generated method stub
		
		Student stu=studentRepository.findById(studentId).orElseThrow(()->new StudentNotFoundException("Student details not found"));
		
		stu.setFirstName(student.getFirstName());
		stu.setLastName(student.getLastName());
		stu.setEmail(student.getEmail());
		stu.setDepartment(student.getDepartment());
		stu.setPhone(student.getPhone());
		
		
		return Optional.of(stu);
	}

	@Override
	public void deleteStudent(long studentId) {
		// TODO Auto-generated method stub
		studentRepository.deleteById(studentId);
		System.out.println(studentId +"Student Details deleted successfully");
	}

}
