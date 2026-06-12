package com.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.education.entity.Exam;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

}