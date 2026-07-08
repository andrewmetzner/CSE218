package p1;

import java.util.Objects;

public class Student implements Comparable<Student> {
	private String name;
	private double gpa;
	private int id;
	
	public Student(String name, double gpa, int id) {
		this.name = name;
		this.gpa = gpa;
		this.id = id;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(gpa, id, name);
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
		return Double.doubleToLongBits(gpa) == Double.doubleToLongBits(other.gpa) && id == other.id
				&& Objects.equals(name, other.name);
	}

	@Override
	public int compareTo(Student o) {
		return Integer.compare(this.id, o.id);
	}
	
	// HashMap<K, V> ((KEY VALUE PAIR))
	// :: Key: Student object, Value: College object
	// Also possible that
	// :: The Key: ID, Value: Student object
	
	// HashSet<Student>: Holds a set of unique Student objects
	
	
	
	
}
