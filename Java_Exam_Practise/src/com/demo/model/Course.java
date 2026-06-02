package com.demo.model;

public abstract class Course {
	
	private int courseId;
	private String courseName;
	private int duration;
	private double fees;
	private String Status;
	
	public Course(int courseId, String courseName, int duration, double fees, String status) {
		
		this.courseId = courseId;
		this.courseName = courseName;
		this.duration = duration;
		this.fees = fees;
		Status = status;
	}
	
	public int hashcode()
	{
		return courseId;
	}
	
	public boolean equals(Course obj)
	{
		if(this == obj)
			return true;
		if(!(obj instanceof Course))
			return false;
		Course c = (Course) obj;
		return this.courseId == c.courseId;
		
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", duration=" + duration + ", fees="
				+ fees + ", Status=" + Status + "]";
	}
	
	
	
	

}
