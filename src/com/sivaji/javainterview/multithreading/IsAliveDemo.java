package com.sivaji.javainterview.multithreading;


public class IsAliveDemo extends Thread {

    @Override
    public void run() {
        System.out.println("Run method...!");
    }

    public static void main(String[] args) {
        IsAliveDemo aliveDemo = new IsAliveDemo();
        System.out.println("Is Alive Started ? : " + aliveDemo.isAlive());
        aliveDemo.start();
        System.out.println("Is Alive Started ? : " + aliveDemo.isAlive());
//        aliveDemo.start(); // IllegalThreadStateException
    }
}
