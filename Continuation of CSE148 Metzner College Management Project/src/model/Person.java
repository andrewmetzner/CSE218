package model;

import java.io.Serializable;

public abstract class Person implements Serializable {
	private Name name;
	private String id;
	
	private static int idCount = 0;
	
	public Person (String fn, String ln) {
		this.name = new Name(fn, ln);
		id = idFormatter(String.valueOf(idCount++));
		
		// id = String.valueOf(idCount++); 
		// creates idCount 1,2,3..100 rather than 8 digit
	}
	
	/*protected*/ /*public static*/
	public String idFormatter(String rawId) {
		int currentIDLength = rawId.length();
		String padding = "";
		if (currentIDLength < 8) {
			int diff = 8 - currentIDLength;
			for (int i = 0; i < diff; i++) {
				padding += "0";
			}
		}
		return (padding + rawId);
	}

	public Name getName() {
		return name;
	}

	public void setName(Name name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public static int getIdCount() {
		return idCount;
	}

	public static void setIdCount(int idCount) {
		Person.idCount = idCount;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", id=" + id + "]";
	}
	
}
