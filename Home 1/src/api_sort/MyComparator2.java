package api_sort;

import java.util.Comparator;

public class MyComparator2 implements Comparator<Student> {
	
	@Override
	public int compare(Student o1, Student o2) {
	    return Double.compare(o1.getGpa(), o2.getGpa());
	}
	
}
