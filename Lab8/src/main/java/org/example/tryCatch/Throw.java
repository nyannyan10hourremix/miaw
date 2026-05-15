package org.example.tryCatch;

import java.util.Scanner;

public class Throw {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name: ");
        String name = sc.nextLine();
        try{
            if(name.length()<2) throw new Throwable("Too short. ");
        } catch (Throwable e){
            System.out.print(e.getMessage());
        } finally {
            System.out.println("Finished!");
        }
    }
}
