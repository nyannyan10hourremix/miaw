package org.example.interface1;

public class StudentsMed extends Student implements Treaters{
    public void study(){
        System.out.println("Future doctors practicing");
    }
    public void treat(){
        System.out.println("They can treat");
    }
}
