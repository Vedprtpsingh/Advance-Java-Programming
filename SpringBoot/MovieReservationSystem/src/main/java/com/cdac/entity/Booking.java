package com.cdac.entity;

import jakarta.persistence.*;

@Entity
public class Booking {
    @Id
    private int bookingId;

    private String customerName;
    private String mobileNumber;
    private int movieId;
    private int noOfTickets;
    private double totalAmount;

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public int getNoOfTickets() { return noOfTickets; }
    public void setNoOfTickets(int noOfTickets) { this.noOfTickets = noOfTickets; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
