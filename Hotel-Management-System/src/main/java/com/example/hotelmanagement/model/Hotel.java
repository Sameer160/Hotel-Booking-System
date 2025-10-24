package com.example.hotelmanagement.model;

public class Hotel {
    private int id;
    private String name;
    private String location;
    private int rating;

    public Hotel() {}

    public Hotel(int id, String name, String location, int rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.rating = rating;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}
