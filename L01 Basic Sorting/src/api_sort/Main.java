package api_sort;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
	
	public static void main(String[] args) {
		Student[] a = {
				new Student("M", 2.1),
				new Student("V", 1.1),
				new Student("A", 3.1),				
		};
		
		System.out.println("Before sort:\n" + Arrays.toString(a));

//		Arrays.sort(a);
		
//		System.out.println("After sort:\n" + Arrays.toString(a));
		
		// separate comparator class:
//		Arrays.sort(a, new MyComparator());	
		
		
		// anonymous implementation of comparator interface
//		Arrays.sort(a, new Comparator<Student>() {
//			@Override
//			public int compare(Student o1, Student o2) {
//				return o1.getName().compareTo(o2.getName());
//			}
// 		});
		
		// lambda expression
//		Arrays.sort(a, (s1, s2) -> s1.getName().compareTo(s2.getName()));

		// Method Reference version
		Arrays.sort(a, Comparator.comparing(Student::getName));
		
		
		System.out.println("After sort:\n" + Arrays.toString(a));
		
		
		
	}
	
}
