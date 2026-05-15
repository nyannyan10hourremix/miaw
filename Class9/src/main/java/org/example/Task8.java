package org.example;
import java.util.Scanner;
public class Task8 {
    static void main() {
        printWords();
    }
    static void printWords(){
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        for(String w : text.split(" ")){
            if(w.length()%2==0);
            System.out.println(w);
        }
    }
}
