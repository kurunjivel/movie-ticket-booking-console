package com.first.service;

import com.first.model.booking;
import com.first.model.movie;
import com.first.model.seat;
import com.first.model.show;

import java.util.ArrayList;
import java.util.List;

public class bookingService {
    private List<movie> movies = new ArrayList<>();
    private int bookingCounter =1;
    public bookingService() {
        intializeMovies();
    }


    private void intializeMovies() {
        show sh1 = new show(1,"10:15 AM",10);
        show sh2 = new show(2,"2:15 PM",10);
        show sh3 = new show(3,"6:15 PM",10);

        List<show> shows = new ArrayList<>();
        shows.add(sh1);
        shows.add(sh2);
        shows.add(sh3);

        movie mov1= new movie(1,"Interstellar",shows);
        movie mov2 = new movie(2,"Inception",shows);
        movie mov3 = new movie(3,"Oppenheimer",shows);
        movie mov4 = new movie(4,"Gravity",shows);
        movies.add(mov1);
        movies.add(mov2);
        movies.add(mov3);
        movies.add(mov4);
    }


    public void displayMovies(){
        for(movie m:movies){
            System.out.println(m.getMovieId() +" - "+m.getMovieName());
        }
    }

    public movie getMovieById(int movieId){
        for(movie m:movies){
            if(m.getMovieId() == movieId){
                return m;
            }
        }
        return null;
    }

    private List<booking> allbookings = new ArrayList<>();

    public void displayShows(int movieId){
        movie m = getMovieById(movieId);
        if(m==null){
            System.out.println("Movie not found!!");
            return;
        }
        for(show s:m.getShows()){
            System.out.println(s.getShowId() + " - "+s.getShowTime());
        }
    }
    public void displayAvailableSeats(int movieId,int showId){
        movie m = getMovieById(movieId);
        if(m==null)return;
        for(show s:m.getShows()){
            if(s.getShowId() == showId){
                for(seat st : s.getSeats()){
                    if(!st.isSeatBooked()){
                        System.out.println(st.getSeatNumber()+" ");
                    }
                }
                System.out.println();
            }
        }
    }
    public booking bookTicket(int movieId , int showId , List<Integer>seatNumber) {
        movie m = getMovieById(movieId);
        if (m == null) return null;

        for (show s : m.getShows()) {
            if (s.getShowId() == showId) {
                List<seat> seatsToBook = new ArrayList<>();
                for (int seatnumber : seatNumber) {
                    for (seat st : s.getSeats()) {
                        if (st.getSeatNumber() == seatnumber) {
                            if (st.isSeatBooked()) {
                                System.out.println("Seat " + seatnumber + " is already booked!");
                                return null;
                            }
                            seatsToBook.add(st);
                        }
                    }
                }
                for (seat st : seatsToBook) {
                    st.bookSeat();
                }

                booking bk = new booking(
                        bookingCounter++,
                        m, s, seatsToBook
                );
                allbookings.add(bk);
                return bk;
            }
        }
        return null;
    }
    public void viewAllBookings() {

        if (allbookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }

        for (booking booking : allbookings) {

            System.out.println("\nBooking ID: " + booking.getBookingId());
            System.out.println("Movie: " + booking.getMovie().getMovieName());
            System.out.println("Show: " + booking.getShow().getShowTime());

            System.out.print("Seats: ");
            for (seat seat : booking.getBookedseat()) {
                System.out.print(seat.getSeatNumber() + " ");
            }
            System.out.println();
        }
    }

}
