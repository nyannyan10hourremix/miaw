package org.example.idkclass2;

import java.util.ArrayList;
import java.util.Scanner;

public class Marks {
    public static Scanner scanner = new Scanner(System.in);
    public static ArrayList<String> subjects = new ArrayList<>();
    public static ArrayList<Integer> marks = new ArrayList<>();
    public static int sum =0;
    static void main() {
        addmarks();
        findaverage();


    }
    public static void addmarks() {
        for (String subject : subjects) {
            System.out.print("Enter marks for " + subject + ": ");
            int mark = scanner.nextInt();
            marks.add(mark);
            sum += mark;
        }
    }
        public static void findaverage() {
            double average = (double) sum / marks.size();
            for (int i = 0; i < subjects.size(); i++) {
                System.out.println(subjects.get(i) + ": " + marks.get(i));
            }
            System.out.println("Average mark of studetn: " + average);
        }
    }
