package com.sivaji.javainterview.multithreading;

class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("Child thread is running with separate task");
    }
}
public class ExtendingThreadClass {
    public static void main(String[] args){
        System.out.println("Main thread is started....!");
        MyThread thread = new MyThread();
        thread.start();
        System.out.println("Main thread is completed ...!");
    }
}
