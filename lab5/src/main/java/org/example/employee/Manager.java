package org.example.employee;

public class Manager extends Employee{
    @Override
    void calculateSalary(){
        System.out.println("Calculating salary..... Salary is 1000$ ! ");
    }
    @Override
    void displayInfo(){
        System.out.println("Employee: Manager");
        System.out.println("Name: Viki");
        System.out.println("Salary: 1000$");
    }
}
