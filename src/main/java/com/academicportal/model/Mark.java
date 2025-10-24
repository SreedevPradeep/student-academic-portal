package com.academicportal.model;

import java.sql.Timestamp;

public class Mark {
    private int markId;
    private String studentId;
    private String subjectCode;
    private double internalMarks;
    private double externalMarks;
    private double totalMarks;
    private String grade;
    private int semester;
    private String academicYear;
    private String uploadedBy;
    private Timestamp uploadedAt;
    private String subjectName;
    private int credits;

    public Mark() {}

    public Mark(String studentId, String subjectCode, double internalMarks,
                double externalMarks, int semester, String academicYear) {
        this.studentId = studentId;
        this.subjectCode = subjectCode;
        this.internalMarks = internalMarks;
        this.externalMarks = externalMarks;
        this.semester = semester;
        this.academicYear = academicYear;
        calculateTotal();
        calculateGrade();
    }

    public void calculateTotal() {
        this.totalMarks = this.internalMarks + this.externalMarks;
    }

    public void calculateGrade() {
        if (totalMarks >= 90) {
            this.grade = "A+";
        } else if (totalMarks >= 80) {
            this.grade = "A";
        } else if (totalMarks >= 70) {
            this.grade = "B+";
        } else if (totalMarks >= 60) {
            this.grade = "B";
        } else if (totalMarks >= 50) {
            this.grade = "C";
        } else if (totalMarks >= 40) {
            this.grade = "D";
        } else {
            this.grade = "F";
        }
    }

    public double getGradePoint() {
        switch (grade) {
            case "A+": return 10.0;
            case "A": return 9.0;
            case "B+": return 8.0;
            case "B": return 7.0;
            case "C": return 6.0;
            case "D": return 5.0;
            default: return 0.0;
        }
    }

    public boolean isPassed() {
        return totalMarks >= 40;
    }

    // Getters and Setters
    public int getMarkId() { return markId; }
    public void setMarkId(int markId) { this.markId = markId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }

    public double getInternalMarks() { return internalMarks; }
    public void setInternalMarks(double internalMarks) {
        this.internalMarks = internalMarks;
        calculateTotal();
        calculateGrade();
    }

    public double getExternalMarks() { return externalMarks; }
    public void setExternalMarks(double externalMarks) {
        this.externalMarks = externalMarks;
        calculateTotal();
        calculateGrade();
    }

    public double getTotalMarks() { return totalMarks; }
    public void setTotalMarks(double totalMarks) { this.totalMarks = totalMarks; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }

    public String getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }

    public Timestamp getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(Timestamp uploadedAt) { this.uploadedAt = uploadedAt; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    @Override
    public String toString() {
        return "Mark{studentId='" + studentId + "', subjectCode='" + subjectCode +
                "', totalMarks=" + totalMarks + ", grade='" + grade + "'}";
    }
}