package org.example.model;

import org.example.absrtact.Person;

//child class from parent class Person ( STILL IN BETA NOT UPDATED )
public class User extends Person {
    public User(String name) {
        super(name);
    }
    //superclass
    @Override
    //method to show information about user
    public void showInfo() {
        System.out.println("Username: " + name);
    }
}
