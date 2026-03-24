package model;

import java.sql.Timestamp;

public class Show {
    private int showId;
    private int movieId;
    private int theaterId;
    private Timestamp showTime;
    private String showDate;

    public Show() {}

    public Show(int showId, int movieId, int theaterId, Timestamp showTime, String showDate) {
        this.showId = showId;
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.showTime = showTime;
        this.showDate = showDate;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(int theaterId) {
        this.theaterId = theaterId;
    }

    public Timestamp getShowTime() {
        return showTime;
    }

    public void setShowTime(Timestamp showTime) {
        this.showTime = showTime;
    }

    public String getShowDate() {
        return showDate;
    }

    public void setShowDate(String showDate) {
        this.showDate = showDate;
    }
}