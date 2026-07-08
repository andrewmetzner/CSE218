package p1;

public class Main {

	public static void main(String[] args) {
//		PQ<Student> pq = new PQ<>(10);
//		
//		pq.insert(new Student("M", 1.1));
//		pq.insert(new Student("B", 3.1));
//		pq.insert(new Student("Z", 2.1));
//		pq.insert(new Student("K", 4.0));
//		
//		while (!pq.isEmpty()) {
//			System.out.println(pq.remove());
//		}
		
		PQ<Student> pq2 = new PQ<>(Student.class, 10);
		
		pq2.insert(new Student("M", 1.1));
		pq2.insert(new Student("B", 3.1));
		pq2.insert(new Student("Z", 2.1));
		pq2.insert(new Student("K", 4.0));
		
		System.out.println(pq2.peekMin());
		
		
		pq2.showArray();
		
		while (!pq2.isEmpty()) {
			System.out.println(pq2.remove());
		}
		
		
		
		
		
	}

}
