package com.demo.selflearning;

public class Q28_Thread_UsingLambda {

    public static void main(String[] args) {

        Thread t1 = new Thread(() ->
                System.out.println("Thread 1 Running"));

        Thread t2 = new Thread(() ->
                System.out.println("Thread 2 Running"));

        Thread t3 = new Thread(() ->
                System.out.println("Thread 3 Running"));

        t1.start();
        t2.start();
        t3.start();
    }
}
