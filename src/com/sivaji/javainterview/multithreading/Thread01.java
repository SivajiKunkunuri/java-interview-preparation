package com.sivaji.javainterview.multithreading;

public class Thread01 {
    public static void main(String[] args) {
        Thread thread1 = Thread.currentThread();
        String name = thread1.getName();
        System.out.println("Thread name : " + name);

    }
}
