package com.demo.selflearning;

class SharedResource2 {

    public synchronized void waitMethod() {

        try {
            System.out.println(Thread.currentThread().getName()
                    + " is waiting");

            wait();

            System.out.println(Thread.currentThread().getName()
                    + " resumed");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void notifyAllMethod() {

        System.out.println("Notifying all threads...");
        notifyAll();
    }
}

public class Q24_NotifyAll {

    public static void main(String[] args) {

        SharedResource2 obj = new SharedResource2();

        Thread t1 = new Thread(() -> obj.waitMethod(), "Thread-1");
        Thread t2 = new Thread(() -> obj.waitMethod(), "Thread-2");
        Thread t3 = new Thread(() -> obj.waitMethod(), "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        try {
            Thread.sleep(3500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Thread notifier = new Thread(() -> obj.notifyAllMethod());
        notifier.start();
    }
}
