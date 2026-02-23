package org.example.idkclass2;

import java.util.ArrayList;
import java.util.Scanner;

public class Subjects {
    public static Scanner scanner = new Scanner(System.in);
    public static ArrayList<String> subjects = new ArrayList<>();
     static void main() {
        addsubjects();
    }
    public static void addsubjects() {
        while (true) {
            System.out.print("Enter a subject name (or type 'done' to finish): ");
            String subject = scanner.nextLine();
            if (subject.equalsIgnoreCase("done")) {
                break;
            }
            subjects.add(subject);
        }
    }
}
