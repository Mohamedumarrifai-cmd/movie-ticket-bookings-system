package model;

public class Seat {
    private int seatId;
    private int theaterId;
    private String seatNumber;

    public Seat() {}

    public Seat(int seatId, int theaterId, String seatNumber) {
        this.seatId = seatId;
        this.theaterId = theaterId;
        this.seatNumber = seatNumber;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public int getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(int theaterId) {
        this.theaterId = theaterId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
}