package org.example.absrtact;

public abstract class Person {
    protected String name;

//constructor
    public Person(String name) {
        this.name = name;
    }

//abstract method to show user's information
    public abstract void showInfo();
}
