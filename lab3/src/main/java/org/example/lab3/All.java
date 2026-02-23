package org.example.lab3;

import java.util.ArrayList;

public class All {
    String name;
    ArrayList<String> subjects = new ArrayList<>();
    ArrayList<Integer> grades = new ArrayList<>();
    public All(String name){
        this.name = name;
    }
    void addSubjects(String subject){
        subjects.add(subject);
    }
    void addGrades(Integer grade){
        grades.add(grade);
    }
    double findAverage(){
        int sum=0;
        for(int grade:grades){
            sum+=grade;
        } return sum/grades.size();
    }
    void printInfo(){
        System.out.println("Student's name: "+name);
        System.out.println("Student's subjects: "+subjects);
        System.out.println("Student's grades: "+grades);
        System.out.println("GPA: "+findAverage());
    }
}
