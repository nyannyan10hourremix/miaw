package org.example.lab3;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the student's name: ");
        String name = sc.nextLine();
        All obj = new All(name);
        System.out.println("How many subjects? ");
        int count = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i<count;i++){
            System.out.println("Enter subject: "+(i+1));
            String subject = sc.nextLine();
            obj.addSubjects(subject);
            System.out.println("Enter grades: ");
            int grade = sc.nextInt();
            sc.nextLine();
            obj.addGrades(grade);
        }
        obj.printInfo();
    }
}
