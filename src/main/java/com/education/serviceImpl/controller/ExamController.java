package com.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.education.entity.Exam;
import com.education.service.ExamService;

@RestController
@RequestMapping("/api/exam")
public class ExamController {

    @Autowired
    private ExamService examService;

    // Schedule Exam

    @PostMapping("/schedule")
    public Exam scheduleExam(@RequestBody Exam exam) {

        return examService.scheduleExam(exam);
    }

    

    @PutMapping("/update/{examId}")
    public Exam updateExam(@PathVariable Long examId,
                           @RequestBody Exam exam) {

        return examService.updateExam(examId, exam);
    }

    
    @GetMapping("/{examId}")
    public Exam getExamById(@PathVariable Long examId) {

        return examService.getExamById(examId);
    }

    

    @GetMapping("/all")
    public List<Exam> getAllExams() {

        return examService.getAllExams();
    }

    

    @DeleteMapping("/delete/{examId}")
    public String deleteExam(@PathVariable Long examId) {

        examService.deleteExam(examId);

        return "Exam Deleted Successfully";
    }

}