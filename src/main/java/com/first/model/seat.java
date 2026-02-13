package com.first.model;

public class seat {
    private int seatNumber;
    private boolean seatBooked;

    public seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.seatBooked = false;
    }

    public int getSeatNumber() {
        return seatNumber;
    }


    public boolean isSeatBooked() {
        return seatBooked;
    }
    public void bookSeat(){
        this.seatBooked = true;
    }
}
