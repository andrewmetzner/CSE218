package p2_generic_classes;

public class Demo {

	public static void main(String[] args) {
//		Point<Integer> p1 = new Point<>(10, 20);
//		System.out.println(p1);
//		
//		Point<Double> p2 = new Point<>(10.10, 20.20);
//		System.out.println(p2);
//		
//		Point<String> p3= new Point<>("One", "Two");
//		System.out.println(p3);
		
		Point<Integer, Integer> p1 = new Point<>(10,20);
		System.out.println(p1);
		
		Point<Integer, Double> p2 = new Point<>(10, 20.10);
		System.out.println(p2);
		
		Point<String, Double> p3 = new Point<>("Hello",20.20);
		System.out.println(p3);
		
	}

}
