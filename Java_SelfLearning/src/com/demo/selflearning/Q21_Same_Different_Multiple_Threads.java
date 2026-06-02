package com.demo.selflearning;


class SameTask implements Runnable {

 @Override
 public void run() {
     for (int i = 1; i <= 3; i++) {
         System.out.println(Thread.currentThread().getName()
                 + " is executing Same Task : " + i);
     }
 }
}


class Task1 extends Thread {

 @Override
 public void run() {
     for (int i = 1; i <= 3; i++) {
         System.out.println("Task 1 - Printing Numbers: " + i);
     }
 }
}


class Task2 extends Thread {

 @Override
 public void run() {
     for (char ch = 'A'; ch <= 'C'; ch++) {
         System.out.println("Task 2 - Printing Characters: " + ch);
     }
 }
}

public class Q21_Same_Different_Multiple_Threads {

 public static void main(String[] args) {

     System.out.println("=== Same Task Assigned to Multiple Threads ===");

     SameTask task = new SameTask();

     Thread t1 = new Thread(task, "Thread-1");
     Thread t2 = new Thread(task, "Thread-2");

     t1.start();
     t2.start();

     try {
         t1.join();
         t2.join();
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     System.out.println("\n=== Different Tasks Assigned to Multiple Threads ===");

     Task1 t3 = new Task1();
     Task2 t4 = new Task2();

     t3.start();
     t4.start();
 }
}
