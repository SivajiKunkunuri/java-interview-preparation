package com.sivaji.javainterview.multithreading;

public class WithdrawRaceCondition {

    static int balance = 1000;

    public static void main(String[] args) throws InterruptedException {

        Runnable withdraw =() -> {
            int temp = balance;
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
            temp = temp-500;
            balance = temp;
            System.out.println(Thread.currentThread().getName() + " withdraw 500 | Balance now : " + balance);
        };

        Thread t1 = new Thread(withdraw, "Thread-1");
        Thread t2 = new Thread(withdraw, "Thread-2");

        t1.start(); t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance : " + balance);

    }
}
