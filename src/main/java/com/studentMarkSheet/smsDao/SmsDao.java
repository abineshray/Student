package com.studentMarkSheet.smsDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import com.studentMarkSheet.pojoStudent.PojoStudent;
import com.studentMarkSheet.smsEntity.StudentMarkSheet;
import com.studentMarkSheet.smsRepository.SmsRepository;

@Repository
public class SmsDao {

	@Autowired
	SmsRepository sr;
	
	@Autowired
	RestTemplate rt;

	public String postStudentDataWithMarkDetail(List<StudentMarkSheet> markList) {
		
		String url1 = "http://localhost:8080/getStudentData";
		List<PojoStudent> list2 = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoStudent>>() {}).getBody();
		
		markList.forEach(x->{
			list2.forEach(y->{
				if(x.getRollNo()==y.getRollNo()) {
					x.setName(y.getName());
					x.setGender(y.getGender());
					x.setAge(y.getAge());
					x.setCourse(y.getCourse());
					x.setAttendance(y.getAttendance());
				}
			});
			x.setSem1Total(x.getSem1Practicals() + x.getSem1Theory());
			x.setSem2Total(x.getSem2Practicals() + x.getSem2Theory());
		});
				
		sr.saveAll(markList);
		return "Posted Student Data With Mark Details";
	}

	public List<StudentMarkSheet> getStudentDataWithMarkDetail() {
		return sr.findAll();
	}
}
