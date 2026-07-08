package rbt_quiz_study;

import java.util.TreeSet;

public class Demo {

	public static void main(String[] args) {
		TreeSet<Student> setStudent = new TreeSet<>();
		
		Student s1 = new Student("Bob", 4.0);
		Student s2 = new Student("Alice", 2.9);
		Student s3 = new Student("John", 3.5);
		
		setStudent.add(s1);
		setStudent.add(s2);
		setStudent.add(s3);
		
		for(Student students : setStudent) {
			System.out.println(students);
		}
	}

}
