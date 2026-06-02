package com.demo.selflearning;

class Q22_MyThread extends Thread {

    public Q22_MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(getName() + " : " + i);

            
            if (i == 2) {
                System.out.println(getName() + " is yielding...");
                Thread.yield();
            }

            
            try {
                Thread.sleep(1000); // 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Q22_Thread_Methods {

    public static void main(String[] args) {

        Q22_MyThread t1 = new Q22_MyThread("Thread-1");
        Q22_MyThread t2 = new Q22_MyThread("Thread-2");

        t1.start();
        t2.start();

        try {
            
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main Thread Finished");
    }
}
