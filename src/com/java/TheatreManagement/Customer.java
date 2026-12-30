package com.java.theatremanagement;

public class Customer {
    private String name;
    private int age;
    private Theatre theatre = new Theatre();

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String name() {
        return this.name;
    }

    public int age() {
        return this.age;
    }

    public Ticket buyTicket(String name, int age) {
        Ticket ticket = theatre.processPayment(name, age);
        return ticket;
    }
}
