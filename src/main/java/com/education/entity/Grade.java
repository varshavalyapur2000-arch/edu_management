package com.education.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grade")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "grade_id")
    private Long gradeId;

    @Column(name = "enrollment_id")
    private Long enrollmentId;

    @Column(name = "exam_id")
    private Long examId;

    @Column(name = "score")
    private Integer score;

    public Grade() {
    }

    public Grade(Long gradeId, Long enrollmentId,
                 Long examId, Integer score) {
        this.gradeId = gradeId;
        this.enrollmentId = enrollmentId;
        this.examId = examId;
        this.score = score;
    }

    public Long getGradeId() {
        return gradeId;
    }

    public void setGradeId(Long gradeId) {
        this.gradeId = gradeId;
    }

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}