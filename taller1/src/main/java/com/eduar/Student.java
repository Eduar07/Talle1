package com.eduar;


public class Student extends Person {

    int grade;

    public Student(String name, int age, int grade) {
        super(name, age);
        this.grade = grade;
    }

    void study() {
        System.out.println("El estudiante está estudiando");
    }
}