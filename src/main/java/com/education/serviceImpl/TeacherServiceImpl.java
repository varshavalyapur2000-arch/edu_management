package com.education.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.education.entity.Student;
import com.education.entity.Teacher;
import com.education.repository.TeacherRepository;
import com.education.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher updateTeacher(Long teacherId, Teacher teacher) {

        Teacher existingTeacher = teacherRepository.findById(teacherId).orElse(null);

        if (existingTeacher != null) {

            existingTeacher.setName(teacher.getName());
            existingTeacher.setEmail(teacher.getEmail());
            existingTeacher.setDepartment(teacher.getDepartment());

            return teacherRepository.save(existingTeacher);
        }

        return null;
    }

    @Override
    public Teacher getTeacherById(Long teacherId) {
        return teacherRepository.findById(teacherId).orElse(null);
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public void deleteTeacher(Long teacherId) {
        teacherRepository.deleteById(teacherId);
    }

    @Override
    public List<Student> viewEnrolledStudents(Long courseId) {
        // Not implemented because Course does not contain a Student list.
        return null;
    }
}