package model.demo;

public class Bollywood extends Movie {
	
	private String language;
	private String leadActor;
	
	
	public Bollywood(int movieId, String movieName, double duration, int rating, String status, String language,
			String leadActor) {
		super(movieId, movieName, duration, rating, status);
		this.language = language;
		this.leadActor = leadActor;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getLeadActor() {
		return leadActor;
	}
	public void setLeadActor(String leadActor) {
		this.leadActor = leadActor;
	}
	@Override
	public String toString() {
		return "Bollywood [" + super.toString() + ",language=" + language + ", leadActor=" + leadActor + "]";
	}
	
	

}
