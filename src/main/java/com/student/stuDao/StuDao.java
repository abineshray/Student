package com.student.stuDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.student.stuEntity.Student;
import com.student.stuRepository.StuRepository;

@Repository
public class StuDao {

	@Autowired
	StuRepository sr;

	public List<Student> getStudentData() {
		return sr.getStudentData();
	}

	public String putStudentData(Student s, Integer a) {
		Student s1 = sr.findById(a).get();
		s1.setName(s.getName());
		s1.setAge(s.getAge());
		s1.setRollNo(s.getRollNo());
		s1.setGender(s.getGender());
		s1.setCourse(s.getCourse());
		s1.setAttendance(s.getAttendance());
		sr.save(s);
		return "Updated Successfully";
	}

	public String deleteStudentData(Integer a) {
		Student s1 = sr.findById(a).get();
		sr.delete(s1);
		return "Deleted Successfully";
	}


	
}
