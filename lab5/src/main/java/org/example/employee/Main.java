package org.example.employee;

public class Main {
    static void main() {
        Employee obj1 = new Manager();
        Employee obj2 = new Progammer();
        obj1.calculateSalary();
        obj1.displayInfo();
        obj2.calculateSalary();
        obj2.displayInfo();
    }
}
