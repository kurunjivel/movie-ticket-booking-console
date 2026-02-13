package com.first.model;

import java.util.List;
public class movie {
    private int movieId;
    private String movieName;
    private List<show> shows;

    public movie(int movieId, String movieName, List<show> shows) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.shows = shows;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public List<show> getShows() {
        return shows;
    }
}
