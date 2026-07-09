package com.sivaji.javainterview.multithreading;

public class DeadLockExample {
    public static void main(String[] args){
        String resource1 = "Dhoni";
        String resource2 = "Hyderabad";

        Thread t1 = new Thread(){
            @Override
            public void run() {
                synchronized (resource1){
                    System.out.println("Thread 1: locked resource1");
                    try{
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                    }
                    synchronized (resource2){
                        System.out.println("Thread 1: locked resource2");
                    }
                }

            }
        };

        Thread t2 = new Thread(){
            @Override
            public void run() {
                synchronized (resource1){
                    System.out.println("Thread 2: locked resource1");
                    try{
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                    }
                    synchronized (resource2){
                        System.out.println("Thread 2: locked resource2");
                    }
                }

            }
        };

        t1.start(); t2.start();
    }
}
