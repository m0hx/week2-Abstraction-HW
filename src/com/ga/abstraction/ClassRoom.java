package com.ga.abstraction;

public class ClassRoom {

    private final String className;
    private Student studentList;
    private final Teacher teacher;

    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
        this.studentList = null;
    }

    public void getStudentList() {
        if (studentList != null) {
            System.out.println(studentList.toString());
        }
    }

    public void setStudentList(Student student) {
        this.studentList = student;
    }

    public String getClassName() {
        return className;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    @Override
    public String toString() {
        return "ClassRoom: " + className + ", Teacher: " + teacher.getFirstName() + " " + teacher.getLastName();
    }

}
