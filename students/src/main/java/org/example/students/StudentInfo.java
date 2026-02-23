package org.example.students;
import java.util.ArrayList;
public class StudentInfo {
        static String name;
        static ArrayList<String> subjects = new ArrayList<>();
        static ArrayList<Integer> marks = new ArrayList<>();

        static double calculateAverage() {
            int sum = 0;

            for (int mark : marks) {
                sum += mark;
            }

            return (double) sum / marks.size();
        }

        static void clearData() {
            subjects.clear();
            marks.clear();
        }
    }
}
