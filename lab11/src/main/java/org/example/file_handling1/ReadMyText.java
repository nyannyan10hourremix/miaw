package org.example.file_handling1;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ReadMyText {
    static void main() {
        try(FileInputStream input = new FileInputStream("todolist.rtf")){
            int reader;
            while((reader = input.read())!= -1){
                System.out.print((char)reader);
            }
        } catch (Throwable e){
            System.err.println("ERROR "+e.getMessage());
        }
        String texxt = "Ifhskdjhgks";
        try(FileOutputStream writeSomething = new FileOutputStream("todolist.rtf")){
            writeSomething.write(texxt.getBytes());
            System.out.println(" Success! ");
        } catch (Throwable e){
            System.err.println("ERROR "+e.getMessage());
        }
    }
}
