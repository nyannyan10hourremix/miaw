package org.example.mapp;

import java.util.Map;

public class MapExample {
    static void main() {
        Map<Integer, String> map = Map.ofEntries(
        Map.entry(1,"Ramzan"),
        Map.entry(2,"Asemai"),
        Map.entry(3,"Aidai")
        );
        System.out.println(map.size()); //get size of map
        System.out.println(map.keySet()); //get only keys
        System.out.println(map.values());//get only values
        String getItem = map.get(1); //get value of specific key
        System.out.println(getItem);
    }
}
