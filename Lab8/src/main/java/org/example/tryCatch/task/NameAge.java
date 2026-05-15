package org.example.tryCatch.task;

import java.util.Scanner;

public class NameAge {
    static void main() {
        enterNameAge();
    }
    public static void enterNameAge(){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter name: ");
            String name = sc.nextLine();
            System.out.println("Enter age: ");
            int age = sc.nextInt();
            if(age<1 || age>110) throw new Throwable("Incorrect age");
        } catch (Throwable e){
            System.err.println(e.getMessage());
        } finally {

        }
    }
}
