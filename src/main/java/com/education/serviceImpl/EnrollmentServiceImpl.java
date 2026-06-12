package com.education.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.education.entity.Enrollment;
import com.education.repository.EnrollmentRepository;
import com.education.service.EnrollmentService;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Override
    public Enrollment enrollStudent(Enrollment enrollment) {

        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment getEnrollmentById(Long enrollmentId) {

        return enrollmentRepository.findById(enrollmentId).orElse(null);
    }

    @Override
    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository.findAll();
    }

    @Override
    public void deleteEnrollment(Long enrollmentId) {

        enrollmentRepository.deleteById(enrollmentId);
    }

}