package com.example.demo;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Employee {

    int id;
    String name;
    double salary;
    String department;
    String gender;

    public Employee(int id, String name, double salary, String department, String gender) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }


    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", 5000, "IT", "female"),
                new Employee(2, "Bob", 7000, "IT", "male"),
                new Employee(3, "Charlie", 6000, "IT", "male"),
                new Employee(4, "David", 8000, "IT", "male"),
                new Employee(5, "Eve", 9000, "HR", "male"),
                new Employee(6, "Frank", 10000, "HR", "male"),
                new Employee(7, "Grace", 11000, "HR", "female"),
                new Employee(8, "Hank", 4000, "ADMIN", "female")
        );


        //Group employees by department and sort each department's employees by name.



    }

}