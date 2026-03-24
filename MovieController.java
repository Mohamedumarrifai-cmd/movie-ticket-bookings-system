package controller;

import model.Movie;
import model.MovieDB;
import java.util.ArrayList;
import java.util.List;

public class MovieController {

    private MovieDB movieDAO;

    public MovieController() {
        movieDAO = new MovieDB();
    }

    public List<Movie> getAllMovies() {
        return movieDAO.getAllMovies();
    }

    public Movie getMovieDetails(int movieId) {
        return movieDAO.getMovieById(movieId);
    }

    public List<String> getMovieTitles() {
        List<Movie> movies = movieDAO.getAllMovies();
        List<String> titles = new ArrayList<>();
        for (Movie m : movies) {
            titles.add(m.getTitle());
        }
        return titles;
    }

    public boolean addNewMovie(Movie movie) {
        return movieDAO.addMovie(movie);
    }
}