package com.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.education.entity.Student;
import com.education.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

//    // Register Student

    @PostMapping("/register")
    public String registerStudent(@RequestBody Student student) {

        studentService.registerStudent(student);
        return "Student Registered Successfully";
    }

//    // Update Student Profile
//
//    @PutMapping("/update/{studentId}")
//    public Student updateStudent(@PathVariable Long studentId,
//                                 @RequestBody Student student) {
//
//        return studentService.updateStudent(studentId, student);
//    }

    @PutMapping("/update/{studentId}")
    public String updateStudent(@PathVariable Long studentId,
                                @RequestBody Student student) {

        Student updatedStudent = studentService.updateStudent(studentId, student);

        if (updatedStudent != null) {
            return "Student Details Updated Successfully";
        } else {
            return "Student Not Found";
        }
    }
    

    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable Long studentId) {

        return studentService.getStudentById(studentId);
    }

  

    @GetMapping("/all")
    public List<Student> getAllStudents() {

        return studentService.getAllStudents();
    }

    

    @DeleteMapping("/delete/{studentId}")
    public String deleteStudent(@PathVariable Long studentId) {

        studentService.deleteStudent(studentId);

        return "Student Deleted Successfully";
    }

}