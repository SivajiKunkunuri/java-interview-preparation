package com.sivaji.javainterview.multithreading;

public class InterThreadCommBalance {

    int balance = 10000;

    // Deposit
    public synchronized void deposit(int amount){
        System.out.println("Going to deposit");
        balance = balance + amount;
        System.out.println("Balance after deposit is : "  +balance);
        System.out.println("Deposit completed....!");
        notify();
    }

    // Withdraw
    public synchronized void withdraw(int amount){

        System.out.println("Going to withdraw");
        if(balance < amount){
            System.out.println("Less balance, waiting for the deposit....!");
            try{
                wait(); // waiting and releasing the lock
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        balance = balance - amount;
        System.out.println("Withdraw completed "+balance+ " is remaining balance....!");
    }

    public static void main(String[] args){
        // lock created
        InterThreadCommBalance threadCommBalance = new InterThreadCommBalance();

        Thread son = new Thread(){
            @Override
            public void run() {
                threadCommBalance.withdraw(15000);
            }
        };
        son.start();

        Thread father = new Thread(){
            @Override
            public void run() {
                threadCommBalance.deposit(10000);
            }
        };
        father.start();
    }
}
