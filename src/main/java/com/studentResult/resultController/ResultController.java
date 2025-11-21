package com.studentResult.resultController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.studentResult.resultEntity.Result;
import com.studentResult.resultService.ResultService;

@RestController
public class ResultController {
	
	@Autowired
	ResultService rs;
	
	@PostMapping(value = "postResultData")
	public String postResultData() {
		return rs.postResultData();
	}
	
	@GetMapping(value = "getResultData")
	public List<Result> getResultData(){
		return rs.getResultData();
	}
	
	//Provide a service to get topper.
	@GetMapping(value = "getTopper")
	public Result getTopper() {
		return rs.getTopper();
	}
	
	//Provide a service to get Top three rankers
	@GetMapping(value = "getTop3Ranks")
	public List<Result> getTop3Ranks(){
		return rs.getTop3Ranks();
	}
	
	//Provide a service to get students by range of marks like students who scored between 70 and 90.
	@GetMapping(value = "getStudentBetweenRange/{a}/{b}")
	public List<Result> getStudentBetweenRange(@PathVariable Integer a, @PathVariable Integer b){
		return rs.getStudentBetweenRange(a,b);
	}

}
