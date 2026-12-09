package com.example.models;

public class Attraction {
    private int id;
    private String country, city, attraction;
    private int categoryId;
    
    @Override
    public String toString() {
        return "\n" + id + ", " + country + ", " + city + ", " + attraction
                + ", " + categoryId;
    }
    public Attraction() {
    }
    public Attraction(String country, String city, String attraction, int categoryId) {
        this.country = country;
        this.city = city;
        this.attraction = attraction;
        this.categoryId = categoryId;
    }
    public Attraction(int id, String country, String city, String attraction, int categoryId) {
        this.id = id;
        this.country = country;
        this.city = city;
        this.attraction = attraction;
        this.categoryId = categoryId;
    }
    public int getId() {
        return id;
    }
    public String getCountry() {
        return country;
    }
    public String getCity() {
        return city;
    }
    public String getAttraction() {
        return attraction;
    }
    public int getCategoryId() {
        return categoryId;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setAttraction(String attraction) {
        this.attraction = attraction;
    }
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }


}