package com.demo.selflearning;

class SharedResource {

    private boolean available = false;

  
    public synchronized void consume() {

        while (!available) {
            try {
                System.out.println("Consumer is waiting...");
                wait(); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Consumer consumed data");
        available = false;
    }

    
    public synchronized void produce() {

        System.out.println("Producer produced data");
        available = true;

        notify(); 
    }
}

public class Q24_Wait_Notify {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread consumer = new Thread(() -> {
            resource.consume();
        });

        Thread producer = new Thread(() -> {

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            resource.produce();
        });

        consumer.start();
        producer.start();
    }
}
