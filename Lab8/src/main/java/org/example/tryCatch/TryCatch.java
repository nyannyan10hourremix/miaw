package org.example.tryCatch;

import java.net.SocketOption;

public class TryCatch {
    static void main() {
        divide(5,3);
        divide(5,0);
    }
    public static void divide(int a, int b){
        if (b!=0){
            System.out.println(a/b);
        } else {
            System.out.println("ERROR!");
        }
    }
}
