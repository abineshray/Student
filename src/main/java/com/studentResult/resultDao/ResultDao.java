package com.studentResult.resultDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import com.studentResult.resultEntity.Result;
import com.studentResult.resultRepository.ResultRepository;

@Repository
public class ResultDao {

	@Autowired
	ResultRepository rr;

	public String postResultData(List<Result> emptyList1) {
		 rr.saveAll(emptyList1);
		 
		 return "Result Data Posted With Updated Percentage";
	}
}
