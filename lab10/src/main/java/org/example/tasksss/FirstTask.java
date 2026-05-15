package org.example.tasksss;

import java.util.ArrayList;
import java.util.List;

public class FirstTask {
    static void main() {
        List<Integer> number = List.of(312,44,13,53,3,12,4);
        List<Integer> even = new ArrayList<>();
        for (Integer num : number){
            if(num%2==0){
                even.add(num);
            }
        }
        System.out.println(even);
    }
}
