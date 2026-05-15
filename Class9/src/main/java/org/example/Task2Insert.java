package org.example;
import java.util.Scanner;
public class Task2Insert {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String word = sc.nextLine();
        int index = sc.nextInt();
        String sub = text.substring(0,index);
        String sub2 = text.substring(index);
        System.out.println(sub+word+sub2);

    }
}
