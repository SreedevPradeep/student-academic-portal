package com.academicportal.model;

/**
 * Student class demonstrating Inheritance by extending User
 * Implements abstract methods from parent class (Polymorphism)
 */
public class Student extends User {
    private String name;
    private String email;
    private String department;
    private int semester;
    private int batchYear;
    private double cgpa;

    // Constructors
    public Student() {
        super();
    }

    public Student(String userId, String password) {
        super(userId, password, "STUDENT");
    }

    public Student(String userId, String password, String name, String email,
                   String department, int semester, int batchYear) {
        super(userId, password, "STUDENT");
        this.name = name;
        this.email = email;
        this.department = department;
        this.semester = semester;
        this.batchYear = batchYear;
    }

    // Implementing abstract method (Polymorphism - Method Overriding)
    @Override
    public String getDisplayInfo() {
        return String.format("Student: %s (%s) - %s Department, Semester %d",
                name, getUserId(), department, semester);
    }

    // Implementing abstract method
    @Override
    public String getDashboardUrl() {
        return "/student/dashboard.jsp";
    }

    // Student-specific method
    public void calculateCGPA(double totalGradePoints, int totalCredits) {
        if (totalCredits > 0) {
            this.cgpa = totalGradePoints / totalCredits;
        }
    }

    // Encapsulation: Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public int getBatchYear() {
        return batchYear;
    }

    public void setBatchYear(int batchYear) {
        this.batchYear = batchYear;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "userId='" + getUserId() + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", semester=" + semester +
                ", cgpa=" + String.format("%.2f", cgpa) +
                '}';
    }
}