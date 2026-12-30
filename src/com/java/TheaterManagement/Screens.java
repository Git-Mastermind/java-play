package com.java.theatermanagement;

import java.util.ArrayList;
import java.util.List;

public class Screens {
    private int numberOfRows;
    private int numberOfColumns;
    private List<Character> alphabet = new ArrayList<>(List.of('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'));
    public static List<Integer> columns = new ArrayList<>();
    public static List<Character> rows = new ArrayList<>();
    

    public Screens(int numberOfRows, int numberOfColumns) {
        this.numberOfRows = numberOfRows;
        this.numberOfColumns = numberOfColumns;

        for (int i = 0; i < numberOfRows; i++) {
            rows.add(alphabet.get(i));
        }

        for (int i = 1; i < numberOfColumns; i++) {
            columns.add(i);
        }
    }
}
