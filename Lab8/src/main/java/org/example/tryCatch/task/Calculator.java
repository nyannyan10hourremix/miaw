package org.example.tryCatch.task;

import java.util.Scanner;

public class Calculator {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        int b = 0;
        try{
            System.out.println("ENter first number: ");
            a = sc.nextInt();
            System.out.println("Enter second number: ");
            b = sc.nextInt();
        } catch (Exception e){
            System.err.println("Its not a number. ");
        } finally {

        }
        int choice;
        System.out.println("Choose option: ");
        System.out.println("1. + ");
        System.out.println("2. - ");
        System.out.println("3. : ");
        System.out.println("4. * ");
        choice = sc.nextInt();
        try{
            if(choice>4||choice<1) throw new Throwable("Incorrect option! ");
        switch (choice) {
            case 1:
                int result1 = a + b;
                System.out.println("result is: " + result1);
                break;
            case 2:
                int result2 = a - b;
                System.out.println("result is: " + result2);
                break;
            case 3:
                if (b==0) throw new Throwable("Cannot divide by zero. ");
                int result3 = a/b;
                System.out.println("result is: "+ result3);
                break;
            case 4:
                int result4 = a*b;
                System.out.println("result is: "+result4);
        }
        } catch(Throwable e){
            System.err.println("Error "+e.getMessage());
        } finally {
        }
    }
}
