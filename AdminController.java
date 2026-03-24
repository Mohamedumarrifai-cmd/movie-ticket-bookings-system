package controller;

import model.*;
import java.util.List;

public class AdminController {
    private AdminDB adminDAO;
    private MovieDB movieDAO;
    private ShowDB showDAO;
    private TheaterDB theaterDAO;

    public AdminController() {
        adminDAO = new AdminDB();
        movieDAO = new MovieDB();
        showDAO = new ShowDB();
        theaterDAO = new TheaterDB();
    }

    public boolean adminLogin(String email, String password) {
        Admin admin = adminDAO.authenticate(email, password);
        return admin != null;
    }

    public List<Movie> getAllMovies() {
        return movieDAO.getAllMovies();
    }

    public Movie getMovieById(int movieId) {
        return movieDAO.getMovieById(movieId);
    }

    public boolean addMovie(Movie movie) {
        return movieDAO.addMovie(movie);
    }

    public boolean updateMovie(Movie movie) {
        return movieDAO.updateMovie(movie);
    }

    public boolean deleteMovie(int movieId) {
        return movieDAO.deleteMovie(movieId);
    }

    public List<Show> getAllShows() {
        return showDAO.getAllShows();
    }

    public Show getShowById(int showId) {
        return showDAO.getShowById(showId);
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

    public List<Theater> getAllTheaters() {
        return theaterDAO.getAllTheaters();
    }

    public Theater getTheaterById(int theaterId) {
        return theaterDAO.getTheaterById(theaterId);
    }
}