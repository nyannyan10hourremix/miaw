package org.example; //check how many variables that greater than previous one
import java.util.Scanner;
public class Task4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[i - 1]) {
                count++;
            }
        } System.out.println(count);
    }
}
