package org.example.interface1;

abstract class Student {
    private String name;
    void attendClass(){
        System.out.println("Student present");
    }
    abstract void study();
}
