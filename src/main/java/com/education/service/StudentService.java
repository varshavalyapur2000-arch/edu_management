package com.education.service;

import java.util.List;

import com.education.entity.Student;

public interface StudentService {

    Student registerStudent(Student student);

    Student updateStudent(Long studentId, Student student);

    Student getStudentById(Long studentId);

    List<Student> getAllStudents();

    void deleteStudent(Long studentId);

}