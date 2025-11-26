package com.ga.abstraction;

public class Demo {

    // default constructor
    public Demo() {
    }

    public static void main(String[] args) {
        // Create a teacher
        Teacher teacher = new Teacher("Ahmed", "Ali");
        teacher.Teach("Java");

        // Create students - demonstrating both constructors
        // Constructor 1: with gradeName and currentGrade (numeric score)
        Student student1 = new Student("Sara", "Mohammed", "First Grade", 85.0);

        // Constructor 2: with gradeName only (currentGrade defaults to 0)
        Student student2 = new Student("Zainab", "Hussain", "Second Grade");

        // Create a classroom
        ClassRoom classRoom = new ClassRoom("Java 101", teacher);
        classRoom.setStudentList(student1);

        // Show both students information
        System.out.println("Student 1 - " + student1.toString());
        System.out.println("Student 2 - " + student2.toString());
        System.out.println();

        // Create school
        School school = new School();
        school.setCampusName("BIBF");
        school.addClassRoom(classRoom);

        // Test student learning
        student1.Learn();
        student2.Learn();

        // Display classroom info
        System.out.println(classRoom.toString());
        classRoom.getStudentList();
    }
}
