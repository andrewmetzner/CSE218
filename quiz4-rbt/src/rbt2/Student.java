package rbt2;

public class Student implements Comparable<Student> {
	private String name;
	private double gpa;
	
	public Student(String name, double gpa) {
		this.name = name;
		this.gpa = gpa;
	}
	
	public String toString() {
		return "[" + name + ", " + gpa + "]";
	}

	@Override
	public int compareTo(Student o) {
//		return this.name.compareTo(o.name);
		return Double.compare(o.gpa, gpa);
	}
}
