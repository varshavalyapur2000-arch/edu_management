package com.education.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.education.entity.Grade;
import com.education.repository.GradeRepository;
import com.education.service.GradeService;

@Service
public class GradeServiceImpl implements GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    @Override
    public Grade addGrade(Grade grade) {
        return gradeRepository.save(grade);
    }

    @Override
    public Grade updateGrade(Long gradeId, Grade grade) {

        Grade existingGrade = gradeRepository.findById(gradeId).orElse(null);

        if (existingGrade != null) {

            existingGrade.setEnrollmentId(grade.getEnrollmentId());
            existingGrade.setExamId(grade.getExamId());
            existingGrade.setScore(grade.getScore());

            return gradeRepository.save(existingGrade);
        }

        return null;
    }

    @Override
    public Grade getGradeById(Long gradeId) {
        return gradeRepository.findById(gradeId).orElse(null);
    }

    @Override
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    @Override
    public void deleteGrade(Long gradeId) {
        gradeRepository.deleteById(gradeId);
    }
}