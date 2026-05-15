package org.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Task3 {
    static void main() {
        Task3 obj = new Task3();
        obj.twoList();
    }
    void twoList() {
        ArrayList<String> names1 = new ArrayList<>();
        ArrayList<String> names2 = new ArrayList<>();
        names1.add("Vi");
        names1.add("Isa");
        names1.add("Ernest");
        names2.add("Bermet");
        names2.add("Meder");
        names2.add("Denis");
        System.out.println("First list: "+names1);
        System.out.println("Second list: "+names2);
        names1.addAll(names2);
        System.out.println("Combined lists: "+names1);
        Collections.sort(names1);
        System.out.println("Sorted combined list: "+names1);

        for(int i = names1.size()-1; i>=0;i--){
            if(names1.get(i).length()<4){
                names1.remove(i);
            }
        } System.out.println("Names which lenght greater than 4: "+names1);
        names1.removeIf(s -> s.length()<6);
        System.out.println("Names which length greater than 6: "+names1);
    }
}
// size - razmer spiska ArrayList
// length() - dlina stroki
// length - dlina massiva Array
