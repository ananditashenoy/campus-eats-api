package com.campuseats.api;

public class Restaurant {
    private String name;
    private String type;
    private String whatToTry;
    private double  minPrice;
    private double  maxPrice;
    private int minutesAway;
    private String cuisine;

    public Restaurant(String name, String type, String whatToTry, double minPrice, double maxPrice, int minutesAway, String cuisine) {
        this.name = name;
        this.type = type;
        this.whatToTry = whatToTry;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.minutesAway = minutesAway;
        this.cuisine = cuisine;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getWhatToTry() {
        return whatToTry;
    }

    public double getMinPrice() {
        return minPrice;
    }

    public double getMaxPrice() {
        return maxPrice;
    }

    public int getMinutesAway() {
        return minutesAway;
    }

    public String getCuisine() {
        return cuisine;
    }
}

