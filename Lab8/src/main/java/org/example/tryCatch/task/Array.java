package org.example.tryCatch.task;

import java.util.Scanner;

public class Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("How many numbers you want: ");
            int n = sc.nextInt();
            int[] array = new int[n];
            for (int i = 0; i < array.length; i++) {
                System.out.println("Enter element: ");
                array[i] = sc.nextInt();
            }
            System.out.println("Enter index of element to see number: ");
            int j = sc.nextInt();
            System.out.println("Element of "+j+" is "+array[j]);
        } catch (Exception e){
            System.err.println(e.getMessage()+". Non exist element. ");
        } catch (Throwable d){
            System.err.println(d.getMessage()+". Not a number");
        } finally {
        }
    }
}
