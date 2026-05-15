package org.example.students;

import java.util.HashMap;
import java.util.Map;

public class Student extends Person{
    private Map<String, Double> courses;

    public Student(int id, String name) {
        super(id, name);
        courses = new HashMap<>();
    }

    public void addCourse(String course, double grade) throws InvalidGradeException {
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeException("Grade must be between 0 and 100.");
        }
        courses.put(course, grade);
    }

    public double calculateGPA() {
        if (courses.isEmpty()) return 0;
        double sum = 0;
        for (double g : courses.values()) {
            sum += g;
        }
        return sum / courses.size();
    }

    public Map<String, Double> getCourses() {
        return courses;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Courses: " + courses);
        System.out.println("GPA: " + calculateGPA());
    }

}
