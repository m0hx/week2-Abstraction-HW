package com.ga.abstraction;

public class Student extends Person implements IStudentRole {
    private double currentGrade;

    public Student(String firstName, String lastName, String gradeName) {
        super(firstName, lastName);
        this.currentGrade = 0;
    }

    public Student(String firstName, String lastName, String gradeName, double currentGrade) {
        super(firstName, lastName);
        this.currentGrade = currentGrade;
    }

    @Override
    public void Learn() {
        System.out.println(getFirstName() + " " + getLastName() + " is learning.");
    }

    public double getCurrentGrade() {
        return currentGrade;
    }

    public void setCurrentGrade(double currentGrade) {
        this.currentGrade = currentGrade;
    }

    @Override
    public String toString() {
        return "Student: " + getFirstName() + " " + getLastName() + ", Grade: " + currentGrade;
    }
}
