package com.student.stuRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.student.stuEntity.Student;

public interface StuRepository extends JpaRepository<Student, Integer>{

	@Query(value = "select * from student.student_details", nativeQuery = true)
	List<Student> getStudentData();



}
