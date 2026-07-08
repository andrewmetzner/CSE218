package model;

import java.io.Serializable;

public class Course implements Serializable {
	private String courseName;
	private String courseTitle;
	private String courseDescription;
	private double credits;
	private CourseStatus courseStatus;
	
	public Course(String courseName, String courseTitle, String courseDescription, double credits,
			CourseStatus courseStatus) {
		super();
		this.courseName = courseName;
		this.courseTitle = courseTitle;
		this.courseDescription = courseDescription;
		this.credits = credits;
		this.courseStatus = courseStatus;
	}
	
	public Course(String courseName) {
		super();
		this.courseName = courseName;
	}

	public CourseStatus getCourseStatus() {
		return courseStatus;
	}

	public void setCourseStatus(CourseStatus courseStatus) {
		this.courseStatus = courseStatus;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseTitle() {
		return courseTitle;
	}

	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}

	public String getCourseDescription() {
		return courseDescription;
	}

	public void setCourseDescription(String courseDescription) {
		this.courseDescription = courseDescription;
	}

	public double getCredits() {
		return credits;
	}

	public void setCredits(double credits) {
		this.credits = credits;
	}

	@Override
	public String toString() {
		return "[" + courseName + "] " + courseTitle 
				+ "\n\t\t Description: " + courseDescription + 
				" \n\t\t Credits: " + credits + " / Status: " + courseStatus
				+ "\n-----------------------------------------------------------------------------------------------------";
	}
	
}
