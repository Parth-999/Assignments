package com.demo.model;

public class OnlineCourse extends Course {
	
	private String platformName;
	private String instructorName;
	
	
	public OnlineCourse(int courseId, String courseName, int duration, double fees, String status,
			String platformName, String instructorName) {
		super(courseId, courseName, duration, fees, status);
		this.platformName = platformName;
		this.instructorName = instructorName;
	}


	@Override
	public String toString() {
		return "OnlineCourse [" + super.toString() + ",platformName=" + platformName + ", instructorName=" + instructorName + "]";
	}
	
	
	
	
	

}
