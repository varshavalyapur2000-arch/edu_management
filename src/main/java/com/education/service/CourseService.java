package com.education.service;

import java.util.List;

import com.education.entity.Course;

public interface CourseService {

    Course createCourse(Course course);

    Course updateCourse(Long courseId, Course course);

    Course getCourseById(Long courseId);

    List<Course> getAllCourses();

    void deleteCourse(Long courseId);

}