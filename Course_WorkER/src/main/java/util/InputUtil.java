package util;

import java.util.Scanner;

public class InputUtil {
    private static Scanner scanner = new Scanner(System.in);

    public static int getInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Enter number!");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static String getString() {
        return scanner.next();
    }
}