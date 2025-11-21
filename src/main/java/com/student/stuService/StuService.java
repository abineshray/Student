package com.student.stuService;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.globalExceptionHandler.AgeLessThan18Exception;
import com.student.stuDao.StuDao;
import com.student.stuEntity.Student;
import com.student.stuRepository.StuRepository;

@Service
public class StuService {

	@Autowired
	StuDao sd;
	
	@Autowired
	StuRepository sr;

	public String postStudentData(List<Student> s) throws AgeLessThan18Exception{
		
		List<Student> studentsAbove18 = new ArrayList<>();
		List<Student> studentsBelow18 = new ArrayList<>();
		
		for(Student a : s) {
			if(a.getAge() < 18) {
				studentsBelow18.add(a);
			}
			else {
				studentsAbove18.add(a);
			}
		}
		sr.saveAll(studentsAbove18);
		
		if(!studentsBelow18.isEmpty()) {
			for(Student x : studentsBelow18) {
				throw new AgeLessThan18Exception("Student age less than 18 ---> RollNumber --->" + x.getRollNo());
			}
		}
		return "Posted Successfully";
	}

	public List<Student> getStudentData() {
		return sd.getStudentData();
	}

	public String putStudentData(Student s, Integer a) {
		return sd.putStudentData(s,a);
	}

	public String deleteStudentData(Integer a) {
		return sd.deleteStudentData(a);
	}
	
}
