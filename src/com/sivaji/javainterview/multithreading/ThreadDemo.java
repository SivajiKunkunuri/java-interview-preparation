package com.sivaji.javainterview.multithreading;

class Suffer extends Thread{
    @Override
    public void run() {
        System.out.println("Child Thread is running.....!");
    }
}
public class ThreadDemo {
    public static void main(String[] args) {
        System.out.println("Main method started...!");
        Suffer s1 = new Suffer();
        Suffer s2 = new Suffer();

        s1.start();
        s2.start();

//        System.out.println(10/0);

        System.out.println("Main method ended...!");


    }
}
