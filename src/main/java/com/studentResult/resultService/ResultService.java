package com.studentResult.resultService;

import java.util.*;
import java.util.stream.Collectors;

import com.studentResult.pojo.PojoStudent;
import com.studentResult.pojo.PojoStudentMarkSheet;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import com.studentResult.resultEntity.Result;
import com.studentResult.resultRepository.ResultRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.studentResult.resultDao.ResultDao;

@Service
public class ResultService {

	@Autowired
	ResultDao rd;
	
	@Autowired
	RestTemplate rt;
	
	@Autowired
	ResultRepository rr;
	
	//Get the services from the above created two projects.
	// Find the overall total.
	// Add 5 marks for the students who got 90% in attendance and total should not exceed 100.
	 //Convert the total into percentage
	public String postResultData() {
		
		String url1 = "http://localhost:8080/getStudentData";
		List<PojoStudent> list1 = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoStudent>>() {
		}).getBody();
		
		String url2 = "http://localhost:8081/getStudentDataWithMarkDetail";
		List<PojoStudentMarkSheet> list2 = rt.exchange(url2, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoStudentMarkSheet>>() {
		}).getBody();
		
		ArrayList<Result> emptyList1 = new ArrayList<>();
		
		list1.forEach(x->{
			list2.forEach(y->{
				if(x.getRollNo() == y.getRollNo()) {
					Result a = new Result();
					a.setName(x.getName());
					a.setRollNo(x.getRollNo());
					a.setAttendance(x.getAttendance());
					a.setTotalMarks((y.getSem1Total() + y.getSem2Total())/4);
					if(x.getAttendance() >= 90) {
						if(a.getTotalMarks() <= 95) {
							a.setPercentage(a.getTotalMarks() + 5);
						}
						else if(a.getTotalMarks() == 96) {
							a.setPercentage(a.getTotalMarks() + 4);
						}
						else if(a.getTotalMarks() == 97) {
							a.setPercentage(a.getTotalMarks() + 3);
						}
						else if(a.getTotalMarks() == 98) {
							a.setPercentage(a.getTotalMarks() + 2);
						}
						else if(a.getTotalMarks() == 99) {
							a.setPercentage(a.getTotalMarks() + 1);
						}
						else if(a.getTotalMarks() == 100) {
							a.setPercentage(a.getTotalMarks());
						}
					}
					else {
						a.setPercentage(a.getTotalMarks());
					}
					emptyList1.add(a);
				}
			});
		});
	return rd.postResultData(emptyList1);
	}

	//---------------------------------------------------------//
	
	//Get all result data
	public List<Result> getResultData() {
		return rr.findAll();
	}

	//Provide a service to get topper.
	public Result getTopper() {
		List<Result> x = rr.findAll();
		return x.stream()
				.sorted(Comparator.comparing(Result :: getPercentage).reversed())
				.findFirst()
				.get();
	}

	//Provide a service to get Top three rankers
	public List<Result> getTop3Ranks() {
		List<Result> x = rr.findAll();
		return x.stream()
				.sorted(Comparator.comparing(Result :: getPercentage).reversed())
				.limit(3)
				.collect(Collectors.toList());
				
	}

	//Provide a service to get students by range of marks like students who scored between 70 and 90.
	public List<Result> getStudentBetweenRange(Integer a, Integer b) {
		List<Result> x = rr.findAll();
		return x.stream()
				.filter(y->y.getPercentage()>=a && y.getPercentage()<=b)
				.collect(Collectors.toList());
	}
	
}
	
		
	

