package org.example.absrtact;

abstract class PersonMain {
    String name;
    void sayHello(){
        System.out.println("Hello "+name);
    }
    abstract void work();
}
