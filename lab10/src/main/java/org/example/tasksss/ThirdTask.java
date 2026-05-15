package org.example.tasksss;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class ThirdTask {
    static void main() {
        List<String> list = List.of("M","A","b","dda");
        List<String> list2 = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        String last = list.get(list.size()-1);
        list2.add(last);
        System.out.println(list2);
    }
}
