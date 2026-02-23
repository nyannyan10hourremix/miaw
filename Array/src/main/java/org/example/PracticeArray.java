package org.example;
import java.util.Scanner;
public class PracticeArray {
    static void main() {
        idk();
    }



    static void idk(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] array = new int[a];
        for(int i = 0 ; i<= array.length; i++){
            array[i] = i+1;
            System.out.println(array[i]);
        }
    }
}
