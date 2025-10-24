package com.academicportal.model;

/**
 * Teacher class demonstrating Inheritance by extending User
 * Implements abstract methods from parent class (Polymorphism)
 */
public class Teacher extends User {
    private String name;
    private String email;
    private String department;
    private String specialization;

    // Constructors
    public Teacher() {
        super();
    }

    public Teacher(String userId, String password) {
        super(userId, password, "TEACHER");
    }

    public Teacher(String userId, String password, String name, String email,
                   String department, String specialization) {
        super(userId, password, "TEACHER");
        this.name = name;
        this.email = email;
        this.department = department;
        this.specialization = specialization;
    }

    // Implementing abstract method (Polymorphism - Method Overriding)
    @Override
    public String getDisplayInfo() {
        return String.format("Teacher: %s (%s) - %s, %s Department",
                name, getUserId(), specialization, department);
    }

    // Implementing abstract method
    @Override
    public String getDashboardUrl() {
        return "/teacher/dashboard.jsp";
    }

    // Teacher-specific method
    public boolean canUploadMarks() {
        return true; // Can add more logic here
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

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "userId='" + getUserId() + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", specialization='" + specialization + '\'' +
                '}';
    }
}