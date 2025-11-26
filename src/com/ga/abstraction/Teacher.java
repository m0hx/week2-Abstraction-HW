package com.ga.abstraction;

public class Teacher extends fullTimeInstructor implements ITeacherRole {

    private double salaryRate;

    public Teacher(String firstName, String lastName) {
        super(firstName, lastName);
        this.salaryRate = 0;
    }

    @Override
    public void Teach(String subject) {
        System.out.println(getFirstName() + " " + getLastName() + " is teaching " + subject + ".");
    }

    public double getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(double salaryRate) {
        this.salaryRate = salaryRate;
    }

    @Override
    public String toString() {
        return "Teacher: " + getFirstName() + " " + getLastName();
    }

}
