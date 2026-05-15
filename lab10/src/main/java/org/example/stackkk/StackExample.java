package org.example.stackkk;

import java.util.Stack;

public class StackExample {
    static void main() {
        Stack<Integer> numbers = new Stack<>();
        numbers.push(11);
        numbers.push(1);
        numbers.push(13);
        numbers.push(19);
        System.out.println("Stack before removing: "+numbers);
        System.out.println("Number that removed: "+numbers.pop());
        System.out.println("Stack after removing: "+numbers);
        System.out.println(numbers.empty());
        System.out.println(numbers.search(11));

    }
}
