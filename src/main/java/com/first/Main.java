package com.first;

import com.first.model.*;
import com.first.service.bookingService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        bookingService service = new bookingService();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Movie Ticket Booking");
            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");

            System.out.print("Enter your choice:");
            int choice =sc.nextInt();
            switch (choice) {
                case 1:
                    service.displayMovies();
                    break;
                case 2:
                    handleBooking(service,sc);
                    break;
                case 3:
                    service.viewAllBookings();
                    break;
                case 4:
                    System.out.println("Thank You");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    private static void handleBooking(bookingService service, Scanner sc) {
        System.out.println("\nAvailable Movies:");
        service.displayMovies();
        System.out.println("Enter Movie ID:");
        int movieId = sc.nextInt();
        System.out.println("\nAvailable Shows:");
        service.displayShows(movieId);
        System.out.println("Enter Show ID:");
        int showId = sc.nextInt();
        System.out.println("\nAvailable Seats:");
        service.displayAvailableSeats(movieId, showId);
        System.out.print("\nHow many seats do you want to see?");
        int seats = sc.nextInt();
        List<Integer> seatsList = new ArrayList<>();
        for(int i = 0; i < seats; i++) {
            System.out.print("Enter seat number:");
            seatsList.add(sc.nextInt());
        }

        booking book =service.bookTicket(movieId,showId,seatsList);
        if(book==null) {
            System.out.println("Booking Failed");

        }
        else{
            System.out.println("Booking Successful");
            System.out.println("Booking ID:"+book.getBookingId());
            System.out.println("Movie:"+book.getMovie().getMovieName());
            System.out.println("Show Time:"+book.getShow().getShowTime());
        }

    }
}