package com.first.model;

import java.util.ArrayList;
import java.util.List;
public class show {
    private int showId;
    private String showTime;
    private List<seat> seats;

    public show(int showId, String showTime, int totalSeat) {
        this.showId = showId;
        this.showTime = showTime;
        this.seats = new ArrayList<>();

        for(int i=1;i<=totalSeat;i++){
            seats.add(new seat(i));
        }
    }

    public int getShowId() {
        return showId;
    }

    public String getShowTime() {
        return showTime;
    }

    public List<seat> getSeats() {
        return seats;
    }
}
