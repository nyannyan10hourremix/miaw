package org.example;
import java.util.Scanner;
public class Task7 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Put two numbers to find their sum and turn them into String: ");
        int one = sc.nextInt();
        int two = sc.nextInt();
        int sum = one + two;
        System.out.println(sum);
        String str1 = Integer.toString(one);
        String str2 = Integer.toString(two);
        System.out.println("The sum of numbers and string: "+str1+str2);
    }
}
