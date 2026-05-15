package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Lab3 obj = new Lab3("Misha", 17);
        Lab3 obj2 = new Lab3("Kira", 16);
        Lab3 obj3 = new Lab3("Aitenir", 19);
        obj.printInfo();
        obj2.printInfo();
        obj3.printInfo();
        System.out.println("total students number: "+Lab3.count);
    }
}
