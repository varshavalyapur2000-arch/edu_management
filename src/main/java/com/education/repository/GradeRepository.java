package com.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.education.entity.Grade;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

}