package com.sivaji.javainterview.multithreading;

public class SleepDemo extends Thread{

    @Override
    public void run() {
        for(int i=1; i <=5; i++){
            System.out.println("i value is : " + i);
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.err.println("Thread is interrupted : " + e);
            }
        }
    }

    public static void main(String[] args) {
        SleepDemo demo = new SleepDemo();
        demo.start();
    }
}
