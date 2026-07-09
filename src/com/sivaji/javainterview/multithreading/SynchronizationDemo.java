package com.sivaji.javainterview.multithreading;

public class SynchronizationDemo {

    public static void main(String[] args){
        Table table = new Table();

        new Thread(){
            @Override
            public void run() {
                table.printTable(5);
            }
        }.start();

        new Thread(){
            @Override
            public void run() {
                table.printTable(10);
            }
        }.start();
    }

}

class Table{
    public synchronized void printTable(int num){
        for(int i = 1; i <= 10; i++){
            System.out.println(num+" * " +i+ " = "+(num * i));
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("------------------------------------");
    }
}
