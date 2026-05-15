package org.example.tasksss;

import java.util.Arrays;
import java.util.HashSet;

public class SecondTask {
    static void main() {
        String [] fruits = {"Banana","Chocolate","Chocolate"};
        for (String w:fruits){
            System.out.println(w);
        }
        HashSet<String> items = new HashSet<>(Arrays.asList(fruits));
        System.out.println(items);
    }
}
