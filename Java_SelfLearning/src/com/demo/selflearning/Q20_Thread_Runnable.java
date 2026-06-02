package com.demo.selflearning;

//Thread Class
class MyThread extends Thread {

 @Override
 public void run() {
     for (int i = 1; i <= 5; i++) {
         System.out.println("Thread Class: " + i);
     }
 }
}


class MyRunnable implements Runnable {

 @Override
 public void run() {
     for (int i = 1; i <= 5; i++) {
         System.out.println("Runnable Interface: " + i);
     }
 }
}

public class Q20_Thread_Runnable {

 public static void main(String[] args) {

     
     MyThread t1 = new MyThread();

    
     MyRunnable r1 = new MyRunnable();
     Thread t2 = new Thread(r1);

     
     t1.start();
     t2.start();

     System.out.println("Main Thread Executed");
 }
}