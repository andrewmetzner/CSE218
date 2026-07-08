package api_sort;

import java.util.Objects;

public class Student implements Comparable<Student> {
	private String name;
	private double gpa;
	
	public Student(String name, double gpa) {
		super();
		this.name = name;
		this.gpa = gpa;
	}

	@Override
	public String toString() {
		return "[" + name + ", " + gpa + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(gpa, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Double.doubleToLongBits(gpa) == Double.doubleToLongBits(other.gpa) && Objects.equals(name, other.name);
	}

	@Override
	public int compareTo(Student o) {
//		return this.name.compareTo(o.name);
		
		// sort by GPA, not right way to do it. too prone to errors. when comparing doubles. precision issue.
//		return (int)(this.gpa - o.gpa);  
		
		// Proper way to sort by GPA
		return Double.compare(this.gpa, o.gpa);
		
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
	
	
	
	
	
}
