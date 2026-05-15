package org.example.students;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Top Students");
            System.out.println("5. Pass/Fail Report");
            System.out.println("6. Save to File");
            System.out.println("7. Load from File");
            System.out.println("8. Sort by name");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        Student s = new Student(id, name);

                        System.out.print("How many courses? ");
                        int n = sc.nextInt();
                        sc.nextLine();

                        for (int i = 0; i < n; i++) {
                            System.out.print("Course name: ");
                            String c = sc.nextLine();

                            System.out.print("Grade: ");
                            double g = sc.nextDouble();
                            sc.nextLine();

                            s.addCourse(c, g);
                        }

                        manager.addStudent(s);
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        Student found = manager.searchById(sc.nextInt());
                        if (found != null) found.display();
                        else System.out.println("Npt found");
                        break;

                    case 4:
                        manager.topStudents();
                        break;

                    case 5:
                        manager.passFailReport();
                        break;

                    case 6:
                        FileHandler.saveToFile(manager.getStudents(), "students.rtf");
                        System.out.println("Successfully saved to file! ");
                        break;

                    case 7:
                        manager.getStudents().addAll(
                                FileHandler.loadFromFile("students.rtf"));
                        break;

                    case 8:
                        manager.sortByName();
                        break;
                    case 9:
                        System.out.println("Program end.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InvalidGradeException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Invalid input.");
                sc.nextLine();
            }
        }
    }
}
