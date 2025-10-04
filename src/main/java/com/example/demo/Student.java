package com.example.demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Student {
    private String name;
    private int marks;

    // Constructor
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public static void main(String[] args) {
        //Sort a list of students by their marks and get top 3 students.
        List<Student> students = Arrays.asList(
                new Student("Amit", 85),
                new Student("Rohit", 92),
                new Student("Sneha", 98),
                new Student("Priya", 92),
                new Student("Vikas", 88)
        );

        students.stream()
                .sorted(Comparator.comparingInt(Student::getMarks).reversed())
                .limit(3)
                .forEach(i-> System.out.println(i.getName() + ":" + i.getMarks()));
    }
}