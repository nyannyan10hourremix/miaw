package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {

            while (true) {

                StudentInput.inputStudentData();

                double average = Student.calculateAverage();

                System.out.println("\nStudent: " + Student.name);
                System.out.println("Average mark: " + average);

                System.out.print("\nAdd another student? (yes/no): ");
                String choice = scanner.nextLine();

                Student.clearData();

                if (!choice.equalsIgnoreCase("yes")) {
                    break;
                }
            }

            System.out.println("Program finished.");
        }
    }
}
