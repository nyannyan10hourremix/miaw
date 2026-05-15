package org.example.tasksss;

import java.util.List;
import java.util.Stack;

public class ThirdTaskVariantTwo {
    static void main() {
        List<String> list = List.of("M", "A", "b", "dda");
        Stack<String> secList = new Stack<>();
        secList.addAll(list);
        System.out.println(secList);
        String last = secList.pop();
        System.out.println(last);
    }
}
