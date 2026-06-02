package service.demo;

import java.util.List;

import model.demo.Movie;

public interface MovieService {
	
	boolean addMovie(int ch);

	boolean removeById(int mid);

	boolean updateRating(int mid, int upr);

	boolean updateStatus(int mid);

	List<Movie> showRecomendation(int mty, int mr);

	List<Movie> displayAll();

	List<Movie> displayByType(int mty);

	List<Movie> findByRating(int mr);

	List<Movie> sortByDuration();

	List<Movie> searchByName(String nm);

}
