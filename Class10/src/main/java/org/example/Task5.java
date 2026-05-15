package org.example;
import java.util.Scanner;
public class Task5 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        for(int i=0; i<a.length;i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 1; i < a.length; i++) {
            if((a[i]>0 && a[i+1]>0) || (a[i]<0&&a[i+1]<0)){
                System.out.println("YES");
                return;
            }else{
                System.out.println("NO");
                return;
            }
        }
    }
}
