package com.example.tp4_a.Models;

import java.util.ArrayList;

public class Student {

    private String name;
    private ArrayList<Double> grades;


    public Student(String name, ArrayList<Double> grades) {
        this.name = name;
        this.grades = grades;
    }

    public Student() {
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public String getName() {
        return name;
    }

    public void setGrades(ArrayList<Double> grades) {
        this.grades = grades;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + grades +
                '}';
    }
}
