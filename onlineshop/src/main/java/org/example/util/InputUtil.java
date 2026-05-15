package org.example.util;

import org.example.exception.InvalidInputException;

import java.util.Scanner;
//class working with input(scanner)
public class InputUtil {
    //creating a scnner
    private static Scanner scanner = new Scanner(System.in);
    //in interactive menu we should choose number of choice
    //so we create user-defiined exception class with our own predicted error
    public static int getInt() throws InvalidInputException {
        if (!scanner.hasNextInt()) {
            scanner.next();
            //error when user enter anything but NOT number
            throw new InvalidInputException("Input a NUMBER!");
        }
        return scanner.nextInt();
    }
}
