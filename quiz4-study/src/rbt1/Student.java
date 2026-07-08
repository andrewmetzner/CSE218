package rbt1;

public class Student implements Comparable<Student>{
	private String firstName;
	private String lastName;
	private double gpa;
	
	public Student(String firstName, String lastName, double gpa) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.gpa = gpa;
	}
	
	@Override
	public int compareTo(Student o) {
		return Double.compare(this.gpa, o.gpa);
//		return this.lastName.compareTo(o.lastName);
	}

	@Override
	public String toString() {
		return "[" + firstName + " " + lastName + ", " + gpa + "]";
	}

}
