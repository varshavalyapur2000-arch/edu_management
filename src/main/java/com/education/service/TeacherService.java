package com.education.service;

import java.util.List;

import com.education.entity.Student;
import com.education.entity.Teacher;

public interface TeacherService {

    Teacher addTeacher(Teacher teacher);

    Teacher updateTeacher(Long teacherId, Teacher teacher);

    Teacher getTeacherById(Long teacherId);

    List<Teacher> getAllTeachers();

    void deleteTeacher(Long teacherId);

    List<Student> viewEnrolledStudents(Long courseId);

}