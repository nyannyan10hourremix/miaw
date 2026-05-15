package org.example;
import java.util.Scanner;
public class Practice2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Put text: ");
        String input = sc.nextLine();
        System.out.print("Put the key word: ");
        String name = sc.nextLine();
        boolean check = input.contains(name);
        System.out.println(check);
    }
}
