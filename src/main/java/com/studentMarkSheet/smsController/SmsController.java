package com.studentMarkSheet.smsController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.studentMarkSheet.smsEntity.StudentMarkSheet;
import com.studentMarkSheet.smsService.SmsService;

@RestController
public class SmsController {

	@Autowired
	SmsService ss;
	
	@PostMapping(value = "postStudentDataWithMarkDetail")
	public String postStudentDataWithMarkDetail(@RequestBody List<StudentMarkSheet> markList) {
		return ss.postStudentDataWithMarkDetail(markList);
	}
	
	@GetMapping(value = "getStudentDataWithMarkDetail")
	public List<StudentMarkSheet> getStudentDataWithMarkDetail(){
		return ss.getStudentDataWithMarkDetail();
	}
}
