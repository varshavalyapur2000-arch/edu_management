package com.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.education.entity.Grade;
import com.education.service.GradeService;

@RestController
@RequestMapping("/api/grade")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    

    @PostMapping("/add")
    public Grade addGrade(@RequestBody Grade grade) {

        return gradeService.addGrade(grade);
    }

    
    @PutMapping("/update/{gradeId}")
    public Grade updateGrade(@PathVariable Long gradeId,
                             @RequestBody Grade grade) {

        return gradeService.updateGrade(gradeId, grade);
    }

    

    @GetMapping("/{gradeId}")
    public Grade getGradeById(@PathVariable Long gradeId) {

        return gradeService.getGradeById(gradeId);
    }

    
    @GetMapping("/all")
    public List<Grade> getAllGrades() {

        return gradeService.getAllGrades();
    }

    

    @DeleteMapping("/delete/{gradeId}")
    public String deleteGrade(@PathVariable Long gradeId) {

        gradeService.deleteGrade(gradeId);

        return "Grade Deleted Successfully";
    }

}