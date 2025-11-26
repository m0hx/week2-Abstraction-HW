package com.ga.abstraction;

public class fullTimeInstructor extends Person {
    private double salaryRate;

    public fullTimeInstructor(String firstName, String lastName) {
        super(firstName, lastName);
        this.salaryRate = 0;
    }

    public double getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(double salaryRate) {
        this.salaryRate = salaryRate;
    }
}
