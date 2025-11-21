package com.studentResult.resultRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentResult.resultEntity.Result;

public interface ResultRepository extends JpaRepository<Result, Integer>{

}
