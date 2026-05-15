package org.example.queuee;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    static void main() {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(4);
        queue.offer(78);
        System.out.println(queue);
    }
}
