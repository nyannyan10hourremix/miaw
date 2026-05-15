package org.example.tryCatch.task;

import org.example.tryCatch.TryCatch;

import java.util.Scanner;

public class TaskOne {
    static void main() {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter the number: ");
            int numb = sc.nextInt();
        } catch (Throwable e){
            System.err.println("This is not a number.");
        } finally {
            System.out.println("Finish!");
        }
    }
}
