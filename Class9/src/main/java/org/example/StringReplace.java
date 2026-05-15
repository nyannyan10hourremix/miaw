package org.example;

public class StringReplace {
    static void main() {
        String msg = "It is snowing today again";
        System.out.println(msg.replace('o','a'));
        System.out.println(msg.replace("snowing","raining"));

        String prog = "Java is programming language";
        System.out.println(prog.replace("Java","Python"));
    }
}
