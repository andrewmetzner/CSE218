package kitty;

public class Kitty {
	public boolean isMeowing() { return true; }
	
	public static void main (String[] args) {
		Kitty kitty = new Kitty();
		if (kitty.isMeowing() ) {
			System.out.println("Kitty is cute");
		}
	}
}
