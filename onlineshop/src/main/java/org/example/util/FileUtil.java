package org.example.util;
//STILL IN BETA
import java.io.FileWriter;
import java.io.IOException;
//class for handling files
public class FileUtil {
    //method for saving orders in file
    public static void save(String text) {
        //using try catch and file writer to save a file
        try (FileWriter writer = new FileWriter("orders.rtf",true)) {
            writer.write(text + " ");
        } catch (IOException e) {
            //if any errors will appear it will show info about error
            System.err.println("ERROR! "+e.getMessage());
        }
    }
}
