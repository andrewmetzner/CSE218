package p3_double_ended;

import java.util.function.Consumer;

public class MyConsumer implements Consumer<Link> {

	@Override
	public void accept(Link t) {
		System.out.println(t);
	}

}