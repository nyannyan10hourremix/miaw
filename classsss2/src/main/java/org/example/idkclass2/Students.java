package org.example.idkclass2;

import java.util.ArrayList;
import java.util.Scanner;

public class Students {
    public static Scanner scanner = new Scanner(System.in);
    public static ArrayList<String> studentsNames = new ArrayList<>();

    static void main() {
        addnames();
        Subjects.addsubjects();
        Marks.addmarks();
        Marks.findaverage();
    }

    public static void addnames() {
            System.out.print("Enter a students name: ");
            String name = scanner.nextLine();
    }
}