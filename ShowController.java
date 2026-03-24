package controller;

import model.Show;
import model.ShowDB;
import java.util.List;

public class ShowController {
    private ShowDB showDAO;

    public ShowController() {
        showDAO = new ShowDB();
    }

    public Show getShowById(int showId) {
        return showDAO.getShowById(showId);
    }

    public List<Show> getAllShows() {
        return showDAO.getAllShows();
    }

    public List<Show> getShowsByMovieAndDate(int movieId, String showDate) {
        return showDAO.getShowsByMovieAndDate(movieId, showDate);
    }

    public List<Show> getShowsByTheaterAndDate(int theaterId, String showDate) {
        return showDAO.getShowsByTheaterAndDate(theaterId, showDate);
    }

    public boolean addShow(Show show) {
        return showDAO.addShow(show);
    }

    public boolean updateShow(Show show) {
        return showDAO.updateShow(show);
    }

    public boolean deleteShow(int showId) {
        return showDAO.deleteShow(showId);
    }
}