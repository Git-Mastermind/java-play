package com.java.theatermanagement;

import java.util.List;
import java.util.ArrayList;

public class Theater {
    private Address address;
    private Screens screens;

    private static List<Integer> boughtSeatColumns= new ArrayList<>();
    private static List<Character> boughtSeatRows = new ArrayList<>();
    

    public Theater(Address address, Screens screens) {
        this.address = address;
        this.screens = screens;
    }

    public void buyTicket() {
        if (boughtSeatColumns.size() == 0 && boughtSeatRows.size() == 0) {
            boughtSeatColumns.add(1);
            boughtSeatRows.add('a');
        }
        else {
            Integer lastSeatNumberGiven = boughtSeatColumns.getLast();
            Integer newSeatNumber = 0;
            if (lastSeatNumberGiven == 1) {
                newSeatNumber = 9;
            }
            else if (lastSeatNumberGiven > (Screens.columns.size() / 2)) {
                newSeatNumber = boughtSeatColumns.get(boughtSeatColumns.indexOf(lastSeatNumberGiven) - 1) + 1;
            }
            else {
                newSeatNumber = boughtSeatColumns.get(boughtSeatColumns.indexOf(lastSeatNumberGiven) - 1) - 1;
            }
            Character lastSeatLetterGiven = boughtSeatRows.get(boughtSeatRows.size() - 1);
            Character newSeatLetter = 'a';
            if (lastSeatLetterGiven == 'a') {
                newSeatLetter = 'f';
            }
            else if (boughtSeatRows.indexOf(lastSeatLetterGiven) > (Screens.rows.size() / 2)) {
                newSeatLetter = boughtSeatRows.get(boughtSeatRows.indexOf(boughtSeatRows.get(lastSeatLetterGiven)) + 1);
            }
            else {
                newSeatLetter = Screens.rows.get(boughtSeatRows.indexOf(boughtSeatRows.get(lastSeatLetterGiven - 1)) - 1);
            }
            
            int newSeatLetterIndex = (Screens.rows.size() - 1) - Screens.rows.indexOf(lastSeatLetterGiven);
            
            boughtSeatColumns.add(newSeatNumber);
            boughtSeatRows.add(newSeatLetter);
            System.out.println(boughtSeatColumns);
            System.out.println(boughtSeatRows);

        }
    }
}

