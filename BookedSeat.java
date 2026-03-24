package model;

public class BookedSeat {
    private int id;
    private int bookingId;
    private int showId;
    private String seatNumber;

    // Constructors, getters and setters
    public BookedSeat() {}

    public BookedSeat(int id, int bookingId, int showId, String seatNumber) {
        this.id = id;
        this.bookingId = bookingId;
        this.showId = showId;
        this.seatNumber = seatNumber;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}