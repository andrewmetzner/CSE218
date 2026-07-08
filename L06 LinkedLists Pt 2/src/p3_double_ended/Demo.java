package p3_double_ended;

import java.util.Optional;
import java.util.function.Consumer;

public class Demo {

	public static void main(String[] args) {
		LinkList list = new LinkList();
		System.out.println(list.isEmpty());

		list.insertFirst(1, 1.1);
		list.insertFirst(2, 2.2);
		list.insertFirst(3, 3.3);
		list.insertFirst(4, 4.1);
		list.insertFirst(5, 5.2);
		list.insertFirst(6, 6.3);

		System.out.println(list.isEmpty());
		list.display();

		list.insertFirst(7, 7.3);
		list.insertLast(8, 8.3);

		list.display();

		list.deleteFirst().display();
		System.out.println();

		Optional<Link> result = list.deleteLast();
		
//		result.ifPresent(tt -> System.out.println(tt));
		result.ifPresent(System.out::println);
		
//		result.ifPresent(new Consumer<Link>() {
//
//			@Override
//			public void accept(Link t) {
//				System.out.println(t);
//			}
//			
//		});
//			
//		result.ifPresent(new MyConsumer());
//		
		System.out.println(result.orElse(new Link(100, 100.3)));
		
//		if(result.isPresent()) {
//			System.out.println(result.get());
//		} else {
//			System.out.println("There is no link returned");
//		}

		System.out.println();
//		
		list.display();
	}

}