package com.booking.ticketengine;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "seats")
public class Seat {

    @Id
    private String id;
    private boolean booked;
    private String bookedBy;

    // Required no-arg constructor for JPA
    public Seat() {}

    public Seat(String id) {
        this.id = id;
        this.booked = false;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }

    public String getBookedBy() { return bookedBy; }
    public void setBookedBy(String bookedBy) { this.bookedBy = bookedBy; }
}