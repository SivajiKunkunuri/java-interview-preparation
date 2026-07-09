package com.sivaji.javainterview.multithreading;

public class StaticSynchronization {

    public static synchronized void printTable(int num){
        for(int i =1 ; i<=10; i++){
            System.out.println(num+" * "+i+" = "+(num * i));

            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("=====================================");
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(){
            @Override
            public void run() {
                StaticSynchronization.printTable(2);
            }
        };

        Thread t2 = new Thread(){
            @Override
            public void run() {
                StaticSynchronization.printTable(4);
            }
        };

        Thread t3 = new Thread(){
            @Override
            public void run() {
                StaticSynchronization.printTable(5);
            }
        };

        t1.start(); t2.start(); t3.start();
    }
}
