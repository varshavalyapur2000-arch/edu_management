package com.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.education.entity.Student;
import com.education.entity.Teacher;
import com.education.service.TeacherService;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;


    @PostMapping("/add")
    public Teacher addTeacher(@RequestBody Teacher teacher) {

        return teacherService.addTeacher(teacher);
    }

    @PutMapping("/update/{teacherId}")
    public Teacher updateTeacher(@PathVariable Long teacherId,
                                 @RequestBody Teacher teacher) {

        return teacherService.updateTeacher(teacherId, teacher);
    }

    @GetMapping("/{teacherId}")
    public Teacher getTeacherById(@PathVariable Long teacherId) {

        return teacherService.getTeacherById(teacherId);
    }

  
    @GetMapping("/all")
    public List<Teacher> getAllTeachers() {

        return teacherService.getAllTeachers();
    }


    @DeleteMapping("/delete/{teacherId}")
    public String deleteTeacher(@PathVariable Long teacherId) {

        teacherService.deleteTeacher(teacherId);

        return "Teacher Deleted Successfully";
    }

    // View Students Enrolled In Course

    @GetMapping("/course/{courseId}/students")
    public List<Student> viewEnrolledStudents(
            @PathVariable Long courseId) {

        return teacherService.viewEnrolledStudents(courseId);
    }

}