package com.java.TheaterManagement;

public class TheaterManagementTester {
    public static void main(String args[]) {
        Address addressTheaterSammamish = new Address("136 239th Way SE");
        Screens screensTheaterSammamish = new Screens(6, 10);
        Theater theaterSammamish = new Theater(addressTheaterSammamish, screensTheaterSammamish);
        theaterSammamish.buyTicket();
        theaterSammamish.buyTicket();
        theaterSammamish.buyTicket();
        theaterSammamish.buyTicket();
        theaterSammamish.buyTicket();
        theaterSammamish.buyTicket();
    }
}
