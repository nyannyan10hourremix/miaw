package org.example.file_handling1;

public class Main {
    static void main() {
        System.out.println((int)'t');
        String text = "Hi";
        for(byte b: text.getBytes()){
            System.out.println(b);
        }
    }
}
