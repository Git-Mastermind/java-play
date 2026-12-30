package com.java.theatremanagement;

public class TheatreManagementTester {
    public static void main(String[] args) {
        Theatre theatre = new Theatre();
        Customer elaraEverhart = new Customer("Elara Everhart", 21);

        Ticket ticket = elaraEverhart.buyTicket("Elara Everhart", 21);
        System.out.println(ticket.seat());

        Customer kieranUnderwood = new Customer("Kieran Underwood", 21);
        Ticket ticket2 = kieranUnderwood.buyTicket("Kieran Underwood", 21);
        System.out.println(ticket2.seat());
    }
}
