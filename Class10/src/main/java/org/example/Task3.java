package org.example; //check how many variables are greater than zero
import java.util.Scanner;
public class Task3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for(int i = 0; i<a.length;i++){
            if(a[i]>0){
                count = a[i]; //=just count +=sum
            }
        }System.out.println(count);
    }
}
