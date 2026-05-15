package org.example.file_handling1;

import java.io.File;

public class CreateFileee {
    static void main() {
        File file = new File("myfile.txt");
        try {
            if(file.createNewFile()){
                System.out.println("File created");
            } else {
                System.err.println("File already exists");
            }
        } catch (Throwable e){
            System.err.println("ERROR!! "+e.getMessage());
        }
        System.out.println("Your file is stored: "+file.getAbsolutePath());
    }
}
