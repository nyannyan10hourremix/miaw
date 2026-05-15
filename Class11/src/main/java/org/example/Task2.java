package org.example;

import java.util.ArrayList;

public class Task2 {
    static void main() {
        longestName();
    }
    static void longestName(){
        ArrayList<String> names = new ArrayList<>();
        names.add("Asema");
        names.add("Bermet");
        names.add("Ali");
        names.add("Alexandra");
        names.add("Amina");
        names.add("Ernest");
        names.add("Zhanara");
        String longest = "";
        for(String i:names){
            if(i.length()>longest.length()){
                longest = i;
            }
        }  System.out.println("Longest name is: "+longest);
    }
}
