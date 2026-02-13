package com.first.model;


import java.util.List;

public class booking {
 private int bookingId;
 private movie movie;
 private show show;
 private List<seat> bookedseat;

 public booking(int bookingId , movie movie, show show, List<seat> bookedseat) {
     this.bookingId = bookingId;
     this.movie = movie;
     this.show = show;
     this.bookedseat = bookedseat;
 }

    public int getBookingId() {
        return bookingId;
    }

    public movie getMovie() {
        return movie;
    }

    public show getShow() {
        return show;
    }

    public List<seat> getBookedseat() {
        return bookedseat;
    }
}
