package org.example.lab4;

public class Person {
    private String name;
    public String getName(){
        return name;
    }
    public String setName(String newName){
        if(newName!= null && !newName.isEmpty() ){
            this.name=newName;
        } else{
            System.out.println("error");
        }
        return newName;
    }
}
