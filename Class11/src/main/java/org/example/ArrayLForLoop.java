package org.example;

import java.util.ArrayList;
public class ArrayLForLoop {
    static void main() {
        int[] list = new int[4];
        list[0]=23;
        list[1]=11;
        list[2]=5;
        list[3]=34;
        for(int i =0; i<list.length;i++){
            System.out.print(list[i]+", ");
        }
        ArrayList<String> days = new ArrayList<>();
        days.add("monday");
        days.add("tuesday");
        days.add("wednesday");
        for(int i =0; i< days.size(); i++){
            System.out.print(days.get(i)+", ");
        }
        for(String i :days){
            System.out.print(i+", ");
        }
    }
}
