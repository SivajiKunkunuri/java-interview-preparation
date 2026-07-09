package com.sivaji.javainterview.multithreading;

public class RailwayReservation {
    public static void main(String... args){
        Customer customer = new Customer(1);
        Thread thread = new Thread(customer, "Rohit");
        Thread thread2 = new Thread(customer, "Virat");

        thread.start(); thread2.start();
    }

}

class Customer implements Runnable{

    private int availableSeat = 1;

    private int wantedSeat;

    public Customer(int wantedSeat){
        this.wantedSeat = wantedSeat;
    }

    @Override
    public void run() {
        String name = null;

        if(availableSeat >= wantedSeat){
            name = Thread.currentThread().getName();
            System.out.println(wantedSeat + " seat is reserved for : " + name);
            availableSeat = availableSeat-wantedSeat;
        }else {
            name = Thread.currentThread().getName();
            System.out.println("Sorry! " +name+ " berth is not available...!");
        }
    }
}
