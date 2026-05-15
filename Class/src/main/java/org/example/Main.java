package org.example;
public class Main {
    int age;
    String name;
    static void main() {
        Main obj = new Main();
       obj.showname();
       obj.showage();
    }
    void showname(){
        name = "Bjork";
        age = 14;
        System.out.println(name);
        System.out.println(age);
    }
    void showage(){
        name = "Bababa";
        age = 29;
        System.out.println(name);
        System.out.println(age);
    }
}
