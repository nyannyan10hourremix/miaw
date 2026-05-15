package org.example.file_handling1;

import java.io.File;
import java.util.Scanner;

public class ReadFilelele {
    static void main() {
        File file = new File("myfile.txt");
        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                System.out.println(data);
            }
        } catch (Throwable e){
            System.err.println("ERROR! "+e.getMessage());
        }
    }
}
