package com.demo.selflearning;

import java.util.LinkedList;
import java.util.Queue;

public class Q16_Queue_LinkedList {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(11);
        queue.add(22);
        queue.add(33);
        queue.add(44);

        System.out.println("Queue after insertion:");
        System.out.println(queue);

        
        System.out.println("\nFront Element: " + queue.peek());

        
        System.out.println("Removed Element: " + queue.poll());

        System.out.println("\nQueue after deletion:");
        System.out.println(queue);

        
        int search = 33;
        if (queue.contains(search)) {
            System.out.println("\n" + search + " found in queue.");
        } else {
            System.out.println("\n" + search + " not found in queue.");
        }

      
        System.out.println("\nQueue Elements:");
        for (Integer num : queue) {
            System.out.println(num);
        }
    }
}
