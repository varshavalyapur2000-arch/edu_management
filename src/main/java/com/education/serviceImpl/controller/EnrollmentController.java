package com.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.education.entity.Enrollment;
import com.education.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollment")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // Enroll Student into Course

    @PostMapping("/add")
    public Enrollment enrollStudent(@RequestBody Enrollment enrollment) {

        return enrollmentService.enrollStudent(enrollment);
    }

    

    @GetMapping("/{enrollmentId}")
    public Enrollment getEnrollmentById(@PathVariable Long enrollmentId) {

        return enrollmentService.getEnrollmentById(enrollmentId);
    }

    
    @GetMapping("/all")
    public List<Enrollment> getAllEnrollments() {

        return enrollmentService.getAllEnrollments();
    }

    
    @DeleteMapping("/delete/{enrollmentId}")
    public String deleteEnrollment(@PathVariable Long enrollmentId) {

        enrollmentService.deleteEnrollment(enrollmentId);

        return "Enrollment Deleted Successfully";
    }

}