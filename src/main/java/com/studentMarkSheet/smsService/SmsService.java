package com.studentMarkSheet.smsService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentMarkSheet.smsDao.SmsDao;
import com.studentMarkSheet.smsEntity.StudentMarkSheet;

@Service
public class SmsService {

	@Autowired
	SmsDao sd;

	public String postStudentDataWithMarkDetail(List<StudentMarkSheet> markList) {
		return sd.postStudentDataWithMarkDetail(markList);
	}

	public List<StudentMarkSheet> getStudentDataWithMarkDetail() {
		return sd.getStudentDataWithMarkDetail();
	}
}
