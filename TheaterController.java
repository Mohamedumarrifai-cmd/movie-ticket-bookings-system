package controller;

import model.Theater;
import model.TheaterDB;
import model.Show;
import model.ShowDB;
import java.util.List;

public class TheaterController {
    private TheaterDB theaterDAO;
    private ShowDB showDAO;

    public TheaterController() {
        theaterDAO = new TheaterDB();
        showDAO = new ShowDB();
    }

    public List<Theater> getAllTheaters() {
        return theaterDAO.getAllTheaters();
    }

    public Theater getTheaterDetails(int theaterId) {
        return theaterDAO.getTheaterById(theaterId);
    }

    public List<Show> getShowsForTheater(int theaterId, String date) {
        return showDAO.getShowsByTheaterAndDate(theaterId, date);
    }
}