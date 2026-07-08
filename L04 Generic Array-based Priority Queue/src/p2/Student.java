package p2;

public class Student extends Person implements Comparable<Student> {
	private String name;
	private double gpa;
	
	public Student(String id, String name, double gpa) {
		super(id);
		this.name = name;
		this.gpa = gpa;
	}

	@Override
	public String toString() {
		return "[" + name + " | " + gpa + "]";
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getGpa() {
		return gpa;
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

	@Override
	public int compareTo(Student o) {
		return this.name.compareTo(o.name);
	}
	
}
