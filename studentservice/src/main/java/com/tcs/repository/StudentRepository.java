package com.tcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
