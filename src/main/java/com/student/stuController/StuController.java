package com.student.stuController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.student.globalExceptionHandler.AgeLessThan18Exception;
import com.student.stuEntity.Student;
import com.student.stuService.StuService;

@RestController
public class StuController {

	@Autowired
	StuService ss;
	
	@PostMapping(value = "postStudentData")
	public String postStudentData(@RequestBody List<Student> s) throws AgeLessThan18Exception{
		return ss.postStudentData(s);
	}
	
	@GetMapping(value = "getStudentData")
	public List<Student> getStudentData(){
		return ss.getStudentData();
	}
	
	@PutMapping(value = "putStudentData/{a}")
	public String putStudentData(@RequestBody Student s, @PathVariable Integer a) {
		return ss.putStudentData(s,a);
	}
	
	@DeleteMapping(value = "deleteStudentData/{a}")
	public String deleteStudentData(@PathVariable Integer a) {
		return ss.deleteStudentData(a);
	}
}
