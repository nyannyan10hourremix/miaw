package org.example.inh;

public class EmployeeClass extends PersonClass { //subclass
    String surname;

    EmployeeClass(String name, String surname, int age, String address, String gender) {
        super(name, age, address, gender);
        this.surname = surname;
    }
    void print () {
        super.print();
        System.out.println("Surname: " + surname);
    }
}
