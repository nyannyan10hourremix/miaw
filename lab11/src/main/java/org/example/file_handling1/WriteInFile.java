package org.example.file_handling1;

import java.io.FileWriter;

public class WriteInFile {
    static void main() {
        try {
            FileWriter fileWriter = new FileWriter("myfile.txt");
            fileWriter.write("\n NYANNYAN NYAN NYAN MEOW MEOW");
            fileWriter.write("\n NYANNYAN NYAN NYAN MEOW MEOW");
            fileWriter.close();
            System.out.println("Successfully written in the gile");
        } catch (Throwable e){
            System.err.println("ERROR!! "+e.getMessage());
        }
    }
}
