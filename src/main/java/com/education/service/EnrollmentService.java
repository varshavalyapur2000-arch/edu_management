package com.education.service;

import java.util.List;

import com.education.entity.Enrollment;

public interface EnrollmentService {

    Enrollment enrollStudent(Enrollment enrollment);

    Enrollment getEnrollmentById(Long enrollmentId);

    List<Enrollment> getAllEnrollments();

    void deleteEnrollment(Long enrollmentId);

}