package model.demo;

public class Hollywood extends Movie {
	
	private String studioName;
	private double budget;
	
	
	public Hollywood(int movieId, String movieName, double duration, int rating, String status, String studioName,
			double budget) {
		super(movieId, movieName, duration, rating, status);
		this.studioName = studioName;
		this.budget = budget;
	}


	public String getStudioName() {
		return studioName;
	}


	public void setStudioName(String studioName) {
		this.studioName = studioName;
	}


	public double getBudget() {
		return budget;
	}


	public void setBudget(double budget) {
		this.budget = budget;
	}


	@Override
	public String toString() {
		return "Hollywood [" + super.toString() + ",studioName=" + studioName + ", budget=" + budget + "]";
	}
	
	

}
