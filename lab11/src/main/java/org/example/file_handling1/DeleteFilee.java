package org.example.file_handling1;

import java.io.File;

public class DeleteFilee {
    static void main() {
        File newObj = new File("myfile.txt");
        try{
            if(newObj.delete()){
                System.out.println("File deleted.");
            } else {
                System.out.println("Delete file");
            }
        } catch (Throwable e){
            System.err.println("ERROR! "+e.getMessage());
        }
    }
}
