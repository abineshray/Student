package com.studentMarkSheet.smsRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentMarkSheet.smsEntity.StudentMarkSheet;

public interface SmsRepository extends JpaRepository<StudentMarkSheet, Integer>{

}
