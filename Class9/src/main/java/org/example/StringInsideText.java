package org.example;

public class StringInsideText {
    static void main() {
        String str1 = "One two and lets Do";
        String str2 = "One";
        String str3 = "four";
        boolean check = str1.contains(str2);
        System.out.println(check);
        boolean check2 = str1.contains(str3);
        System.out.println(check2);
    }
}
