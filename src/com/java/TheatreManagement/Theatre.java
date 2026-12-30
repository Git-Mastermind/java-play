package com.java.theatremanagement;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Theatre {
    private int numOfScreens;
    private Address address;
    private Country country;
    private Random random = new Random();
    public static List<String> filledSeats = new ArrayList<>();

    private Screen screen = new Screen(5,6, "1A");
    

    public Ticket processPayment(String name, int age) {
        boolean isChild = age >= 18;

        String seat = "";
        
        int randomSeatIndex = random.nextInt(0, Screen.seats.size());
        if (Theatre.filledSeats.size() == 0) {
            seat = Screen.seats.get(randomSeatIndex);
        }
        else {
            for (int i = 0; i < Screen.seats.size(); i++) {
                if (!Theatre.filledSeats.contains(Screen.seats.get(randomSeatIndex))) {
                    seat = Screen.seats.get(randomSeatIndex);
                    Theatre.filledSeats.add(Screen.seats.get(randomSeatIndex));
                }
            }
        }
        Ticket ticket = new Ticket(name, isChild, screen, seat);
        return ticket;
    }
}
