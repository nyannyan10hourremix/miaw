package org.example.mapp;

import java.util.HashMap;
import java.util.Map;

public class MapByHashMap {
    static void main() {
        HashMap<String, Integer> mapp = new HashMap<>();
        mapp.put("Misha",17);
        mapp.put("Zhani",18);
        mapp.put("Erni",4);
        System.out.println(mapp);

        //creating new dictionary map
        var map = Map.ofEntries(
                Map.entry("Nurai",18),
                Map.entry("Erlan",17)
        );
        System.out.println(map);
        mapp.putAll(map);
        System.out.println(mapp);

        mapp.put("Asya",45);
        System.out.println(mapp);
    }
}
