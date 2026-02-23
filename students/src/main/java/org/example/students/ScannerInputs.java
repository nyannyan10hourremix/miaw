package org.example.students;
import java.util.Scanner;
public class ScannerInputs {
    static Scanner scanner = new Scanner(System.in);

    static void inputStudentData() {

        System.out.print("Enter student name: ");
        Student.name = scanner.nextLine();

        System.out.print("How many subjects? ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine(); // consume newline

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Enter subject name: ");
            String subject = scanner.nextLine();
            Student.subjects.add(subject);

            System.out.print("Enter mark for " + subject + ": ");
            int mark = scanner.nextInt();
            scanner.nextLine(); // consume newline
            Student.marks.add(mark);
        }
    }
}
