package model;

import java.io.Serializable;

public class Student extends Person implements Serializable {
	private Major major;
	private double gpa;
	private CourseBag miniStudentCourseBag;
	
	public Student(String fn, String ln, Major major, double gpa, CourseBag miniStudentCourseBag) {
		super(fn, ln);
		this.major = major;
		this.gpa = gpa;
		this.miniStudentCourseBag = miniStudentCourseBag;
	}
	
	public Student(String fn, String ln, Major major, double gpa) {
		super(fn, ln);
		this.major = major;
		this.gpa = gpa;
		this.miniStudentCourseBag = new CourseBag(1000);
	}

	public Major getMajor() {
		return major;
	}

	public void setMajor(Major major) {
		this.major = major;
	}

	public double getGpa() {
		return gpa;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

	public CourseBag getMiniStudentCourseBag() {
		return miniStudentCourseBag;
	}

	public void setMiniStudentCourseBag(CourseBag miniStudentCourseBag) {
		this.miniStudentCourseBag = miniStudentCourseBag;
	}

	@Override
	public String toString() {
		return "[" + super.toString() + " \nMajor: " + major + " \nGPA: " + gpa
				+ "\nminiStudentCourseBag:\n" + miniStudentCourseBag + "]";
	}
	
}
