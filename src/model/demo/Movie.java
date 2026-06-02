package model.demo;

public abstract class Movie {
	
	private int movieId;
	private String movieName;
	private double duration;
	private int rating;
	private String status;
	
	public Movie(int movieId, String movieName, double duration, int rating, String status) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.duration = duration;
		this.rating = rating;
		this.status = status;
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", movieName=" + movieName + ", duration=" + duration + ", rating="
				+ rating + ", status=" + status + "]";
	}
	
	

}
