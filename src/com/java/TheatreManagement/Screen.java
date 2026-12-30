package com.java.theatremanagement;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    private int numberOfRows;
    private int numberOfColumns;
    private String screenCode;

    private List<Character> alphabet = new ArrayList<>(List.of('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'));

    private List<Integer> columns = new ArrayList<>();
    private List<Character> rows = new ArrayList<>();

    public static List<String> seats = new ArrayList<>();

    public Screen(int numberOfRows, int numberOfColumns, String screenCode) {
        this.numberOfRows = numberOfRows;
        this.numberOfColumns = numberOfColumns;
        this.screenCode = screenCode;

        for (int i = 1; i <= numberOfColumns; i++) {
            columns.add(i);
        }
        for (int i = 0; i < numberOfRows; i++) {
            rows.add(alphabet.get(i));
        }
        for (int i = 0; i < numberOfColumns; i++) {
            for (int j = 0; j < numberOfRows; j++) {
                seats.add(columns.get(i).toString() + rows.get(j).toString());
            }
        }
        
    }

    public boolean checkIn(Ticket ticket) {
        if (ticket.screen().screenCode == this.screenCode) {
            return true;
        }
        return false;
    }

    public String screenCode() {
        return screenCode;
    }
}
