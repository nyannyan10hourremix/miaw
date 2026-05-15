package org.example.genericccs;

public class Main {
    static void main() {
        GenericsEx<Integer> number = new GenericsEx<>();
        number.set(3);
        System.out.println(number.get());
        GenericsEx<String> text = new GenericsEx<>();
        text.set("MEWOWOWWO");
        System.out.println(text.get());
    }
}
