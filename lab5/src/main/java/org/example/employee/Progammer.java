package org.example.employee;

public class Progammer extends Employee{
    @Override
    void calculateSalary(){
        System.out.println("Calculating salary.... Salary is : 1500$ !");
    }
    @Override
    void displayInfo(){
        System.out.println("Employee: Programmer");
        System.out.println("Name: Kira");
        System.out.println("Salary: 1500$ ");
    }
}
