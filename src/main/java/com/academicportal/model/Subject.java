package com.academicportal.model;

public class Subject {
    private String subjectCode;
    private String subjectName;
    private int credits;
    private int semester;

    public Subject() {}

    public Subject(String subjectCode, String subjectName, int credits, int semester) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.semester = semester;
    }

    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    @Override
    public String toString() {
        return "Subject{subjectCode='" + subjectCode + "', subjectName='" + subjectName + "'}";
    }
}
