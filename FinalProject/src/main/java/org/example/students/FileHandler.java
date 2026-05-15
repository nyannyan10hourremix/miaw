package org.example.students;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class FileHandler {

    public static void saveToFile(List<Student> students, String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                pw.print(s.getId() + ", " + s.getName());
                for (Map.Entry<String, Double> e : s.getCourses().entrySet()) {
                    pw.print(", " + e.getKey() + ": " + e.getValue());
                }
                pw.println();
            }
        } catch (Throwable e) {
            System.err.println("Error saving file. "+e.getMessage());
        }
    }

    public static List<Student> loadFromFile(String fileName) {
        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(", ");
                Student s = new Student(Integer.parseInt(parts[0]), parts[1]);

                for (int i = 2; i < parts.length; i++) {
                    String[] course = parts[i].split(":");
                    s.addCourse(course[0], Double.parseDouble(course[1]));
                }

                students.add(s);
            }

        } catch (Throwable e) {
            System.err.println("Error loading file! ");
        }

        return students;
    }
}
