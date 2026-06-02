package dao.demo;

import java.util.List;

import model.demo.Movie;

public interface MovieDao {

	boolean save(Movie m);

	boolean removeId(int mid);

	boolean updateMrating(int mid, int upr);

	boolean updateMstatus(int mid);

	List<Movie> recomendation(int mty, int mr);

	List<Movie> getAll();

	List<Movie> movieType(int mty);

	List<Movie> getByRating(int mr);

	List<Movie> getSorted();

	List<Movie> getMovie(String nm);

}
