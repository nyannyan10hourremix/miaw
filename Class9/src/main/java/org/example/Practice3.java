package org.example;
import java.util.Scanner;
public class Practice3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Put the text to see its lower and upper cases: ");
        String text = sc.nextLine();
        System.out.println(text.toLowerCase());
        System.out.println(text.toUpperCase());
    }
}