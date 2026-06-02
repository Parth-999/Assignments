package com.demo.selflearning;

public class Q27_Anonymous_Thread_InnerClass {

    public static void main(String[] args) {

      
        Thread t1 = new Thread() {
            @Override
            public void run() {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Thread-1 : " + i);
                }
            }
        };

     
        Thread t2 = new Thread() {
            @Override
            public void run() {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Thread-2 : " + i);
                }
            }
        };

        
        Thread t3 = new Thread() {
            @Override
            public void run() {
                for (char ch = 'A'; ch <= 'C'; ch++) {
                    System.out.println("Thread-3 : " + ch);
                }
            }
        };

        t1.start();
        t2.start();
        t3.start();
    }
}