package org.example.inh;

public class MainInfo {
    static void main() {
        PersonClass person = new PersonClass("Aitenir", 18, "Sovetskaya 40/2", "male");
        person.print();
        EmployeeClass emplyee1 = new EmployeeClass("Viki", "Miller", 16,"ahunbaeva 13", "femake");
        emplyee1.print();
    }
}
