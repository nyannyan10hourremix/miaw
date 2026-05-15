package org.example;

import java.util.ArrayList;

public class Task1 {
    static void main() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Asema");
        names.add("Bermet");
        names.add("Dastan");
        names.add("Adahan");
        names.add("Amina");
        names.add("Ernest");
        names.add("Zhanara");
        System.out.println(names);
        System.out.println(names.size());
        names.remove(2);
        names.remove(1);
        System.out.println(names);
        System.out.println(names.size());
        names.set(0,"Azamat");
        System.out.println(names);
    }
}
