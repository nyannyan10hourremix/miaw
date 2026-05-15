package org.example.students;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void viewStudents() {
        students.forEach(Student::display);
    }

    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName));
    }

    public void topStudents() {
        students.stream()
                .sorted((a, b) -> Double.compare(b.calculateGPA(), a.calculateGPA()))
                .limit(3)
                .forEach(Student::display);
    }

    public void passFailReport() {
        for (Student s : students) {
            System.out.println(s.getName() + ": " +
                    (s.calculateGPA() >= 60 ? "Pass" : "Fail"));
        }
    }

    public List<Student> getStudents() {
        return students;
    }
}
