package com.education.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "exam")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exam_id")
    private Long examId;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "exam_date")
    private LocalDate examDate;

    @Column(name = "title")
    private String title;

    public Exam() {
    }

    public Exam(Long examId, Long courseId,
                LocalDate examDate, String title) {
        this.examId = examId;
        this.courseId = courseId;
        this.examDate = examDate;
        this.title = title;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}