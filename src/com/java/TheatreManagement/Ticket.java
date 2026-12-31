package com.java.theatremanagement;

import java.util.Random;

public class Ticket {
    private String ticketHolderName;
    private boolean isChild;
    private Screen screen;
    private String seat;
    private Random random = new Random();

    public Ticket(String ticketHolderName, boolean isChild, Screen screen, String seat) {
        this.ticketHolderName = ticketHolderName;
        this.isChild = isChild;
        this.screen = screen;
        this.seat = seat;
    }

    public Screen screen() {
        return this.screen;
    }

    public String seat() {
        return this.seat;
    }
    public boolean isChild() {
        return this.isChild;
    }
    
}
