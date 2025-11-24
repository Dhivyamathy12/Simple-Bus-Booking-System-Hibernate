package com.bus.model;

import jakarta.persistence.*;

@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String busName;

    private int totalSeats;

    // Getters and Setters
    public int getId() { return id; }
    public String getBusName() { return busName; }
    public void setBusName(String busName) { this.busName = busName; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
}
