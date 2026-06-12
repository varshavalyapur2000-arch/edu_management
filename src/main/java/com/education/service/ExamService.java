package com.education.service;

import java.util.List;

import com.education.entity.Exam;

public interface ExamService {

    Exam scheduleExam(Exam exam);

    Exam updateExam(Long examId, Exam exam);

    Exam getExamById(Long examId);

    List<Exam> getAllExams();

    void deleteExam(Long examId);

}