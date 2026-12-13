
package com.codegnan.app.cpms.model;

public class Student {

    private int studentId;
    private String studentName;
    private String department;
    private double averagePercentage;
    private String skills;

    public Student() {
    }

    public Student(int studentId, String studentName,
                   String department, double averagePercentage,
                   String skills) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.averagePercentage = averagePercentage;
        this.skills = skills;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getAveragePercentage() {
        return averagePercentage;
    }

    public void setAveragePercentage(double averagePercentage) {
        this.averagePercentage = averagePercentage;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }
}
