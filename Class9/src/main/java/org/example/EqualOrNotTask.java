package org.example;
import java.util.Scanner;
public class EqualOrNotTask {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input 2 strings to see if its same");
        String one = sc.nextLine();
        String two = sc.nextLine();
        boolean check = (one.equals(two));
        System.out.println(check);
    }
}
