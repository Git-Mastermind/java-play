package com.java.theatremanagement;

public class Address {
    private int streetNumber;
    private String ordinalDirection;
    private String streetSuffix;
    public String address;

    public Address(int streetNumber, String ordinalDirection, String streetSuffix) {
        this.streetNumber = streetNumber;
        this.ordinalDirection = ordinalDirection;
        this.streetSuffix = streetSuffix;
        this.address = this.streetNumber +  " " + this.ordinalDirection + " " + this.streetSuffix;
    }
}
