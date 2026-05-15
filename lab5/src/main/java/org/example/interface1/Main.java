package org.example.interface1;

public class Main {
    static void main() {
        Student IT= new StudentzIT();
        Student Med = new StudentsMed();
        IT.study();
        Med.study();
        IT.attendClass();
        Med.attendClass();

    }
}
