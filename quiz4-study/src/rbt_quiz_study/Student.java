package rbt_quiz_study;

public class Student implements Comparable<Student> {
	private String name;
	private double gpa;
	
	public Student(String name, double gpa) {
		this.name = name;
		this.gpa = gpa;
	}
	
	@Override
	public String toString() { return "[" + name + ", " + gpa + "]"; }
	
	@Override
	public int compareTo(Student o) {
//		return Double.compare(this.gpa, o.gpa);
		return name.compareTo(o.name);
	}

}
