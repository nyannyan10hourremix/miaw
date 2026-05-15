package org.example.dequw;
import java.util.Deque;
import java.util.LinkedList;

public class DequeExample {
    static void main() {

        Deque<Integer> deque = new LinkedList<>();
        deque.push(10);
        deque.push(11);
        deque.push(12);

        System.out.println("Stack: "+deque);
        System.out.println(deque.pop());

        Deque<Integer> deque1 = new LinkedList<>();
        deque1.add(10);
        deque1.add(11);
        deque1.add(12);
        System.out.println(deque1);
        System.out.println(deque1.remove());
    }
}
