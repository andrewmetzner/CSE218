package p2;

public class Person {
	String id;

	public Person(String id) {
		super();
		this.id = id;
	}

	@Override
	public String toString() {
		return "{" + id + "}";
	}
	
}
