package com.education.service;

import java.util.List;

import com.education.entity.Grade;

public interface GradeService {

    Grade addGrade(Grade grade);

    Grade updateGrade(Long gradeId, Grade grade);

    Grade getGradeById(Long gradeId);

    List<Grade> getAllGrades();

    void deleteGrade(Long gradeId);

}