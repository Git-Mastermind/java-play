package com.java.TheatreManagement;

public class Address {
    int streetNumber;
    String ordinalDirection;
    String streetSuffix;
    String address;

    public Address(int streetNumber, String ordinalDirection, String streetSuffix) {
        this.streetNumber = streetNumber;
        this.ordinalDirection = ordinalDirection;
        this.streetSuffix = streetSuffix;
        this.address = this.streetNumber +  " " + this.ordinalDirection + " " + this.streetSuffix;
    }
}
