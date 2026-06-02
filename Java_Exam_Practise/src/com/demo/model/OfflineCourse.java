package com.demo.model;

public class OfflineCourse extends Course {
	
	private int classRoomNumber;
	private String location;
	
	public OfflineCourse(int courseId, String courseName, int duration, double fees, String status,
			int classRoomNumber, String location) {
		super(courseId, courseName, duration, fees, status);
		this.classRoomNumber = classRoomNumber;
		this.location = location;
	}

	@Override
	public String toString() {
		return "OfflineCourse [" + super.toString() + ", classRoomNumber=" + classRoomNumber + ", location=" + location + "]";
	}
	
	
	
	

}
