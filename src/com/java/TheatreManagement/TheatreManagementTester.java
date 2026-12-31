package com.java.theatremanagement;

public class TheatreManagementTester {
    public static void main(String[] args) {
        Theatre theatre = new Theatre();
        Customer elaraEverhart = new Customer("Elara Everhart", 21);

        Ticket ticket = elaraEverhart.buyTicket();
        System.out.println(ticket.seat());

        Customer kieranUnderwood = new Customer("Kieran Underwood", 21);
        Ticket ticket2 = kieranUnderwood.buyTicket();
        System.out.println(ticket2.seat());
        System.out.println(ticket.screen().screenCode());
        System.out.println(ticket2.screen().screenCode());
        System.out.println(ticket2.isChild());
    }
}
