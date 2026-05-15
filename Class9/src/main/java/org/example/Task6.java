package org.example;
import java.util.Scanner;
public class Task6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input two sentences to see their length: ");
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        int length1 = str1.length();
        int length2 = str2.length();
        int all = length2+length1;
        System.out.println("The length: "+all);
    }
}
