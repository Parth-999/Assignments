package com.demo.selflearning;

public class Q25_ThreadLocal {

   
    private static ThreadLocal<String> threadLocal =
            new ThreadLocal<>();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            threadLocal.set("Data of Thread-1");

            System.out.println(Thread.currentThread().getName()
                    + " : " + threadLocal.get());
        });

        Thread t2 = new Thread(() -> {

            threadLocal.set("Data of Thread-2");

            System.out.println(Thread.currentThread().getName()
                    + " : " + threadLocal.get());
        });

        t1.start();
        t2.start();
    }
}
