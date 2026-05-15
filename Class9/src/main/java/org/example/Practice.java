package org.example;
import java.util.Scanner;
public class Practice {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Put the text to find its length: ");
        String input = sc.nextLine();
        int length = input.length();
        System.out.println(length);
        Practice obj = new Practice();
        last();
    }
    static void last(){
        Scanner sc1 = new Scanner(System.in);
        System.out.print("Put the text to find its first and last index: ");
        String text = sc1.nextLine();
        char first = text.charAt(0);
        char last = text.charAt(text.length()-1);
        System.out.print(first+" "+last);
    }
}
