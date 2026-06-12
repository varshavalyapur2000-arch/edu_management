package com.education.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.education.entity.Exam;
import com.education.repository.ExamRepository;
import com.education.service.ExamService;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Override
    public Exam scheduleExam(Exam exam) {
        return examRepository.save(exam);
    }

    @Override
    public Exam updateExam(Long examId, Exam exam) {

        Exam existingExam = examRepository.findById(examId).orElse(null);

        if (existingExam != null) {

            existingExam.setCourseId(exam.getCourseId());
            existingExam.setExamDate(exam.getExamDate());
            existingExam.setTitle(exam.getTitle());

            return examRepository.save(existingExam);
        }

        return null;
    }

    @Override
    public Exam getExamById(Long examId) {
        return examRepository.findById(examId).orElse(null);
    }

    @Override
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    @Override
    public void deleteExam(Long examId) {
        examRepository.deleteById(examId);
    }
}