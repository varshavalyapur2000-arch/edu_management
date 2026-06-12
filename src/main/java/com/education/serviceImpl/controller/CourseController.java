
package com.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.education.entity.Course;
import com.education.service.CourseService;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    
    @PostMapping("/create")
    public Course createCourse(@RequestBody Course course) {

        return courseService.createCourse(course);
    }

    

    @PutMapping("/update/{courseId}")
    public Course updateCourse(@PathVariable Long courseId,
                               @RequestBody Course course) {

        return courseService.updateCourse(courseId, course);
    }

    

    @GetMapping("/{courseId}")
    public Course getCourseById(@PathVariable Long courseId) {

        return courseService.getCourseById(courseId);
    }

    

    @GetMapping("/all")
    public List<Course> getAllCourses() {

        return courseService.getAllCourses();
    }

    
    @DeleteMapping("/delete/{courseId}")
    public String deleteCourse(@PathVariable Long courseId) {

        courseService.deleteCourse(courseId);

        return "Course Deleted Successfully";
    }

}