package com.sivaji.javainterview.multithreading;

public class ProblemWithObjectLevelSync {

    public static void main(String[] args) {
        PrintTable printTable = new PrintTable();
        PrintTable printTable1 = new PrintTable();

        Thread t1 = new Thread(){
            @Override
            public void run() {
                printTable.printTable(2);
            }
        };

        Thread t2 = new Thread(){
            @Override
            public void run() {
                printTable.printTable(4);
            }
        };

        Thread t3 = new Thread(){
            @Override
            public void run() {
                printTable1.printTable(5);
            }
        };

        Thread t4 = new Thread(){
            @Override
            public void run() {
                printTable1.printTable(10);
            }
        };
        t1.start(); t2.start(); t3.start(); t4.start();
    }
}

class PrintTable{
    public synchronized void printTable(int num){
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
}
