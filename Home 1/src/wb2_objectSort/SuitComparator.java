package wb2_objectSort;

import java.util.Comparator;

//Sort by Suit Name (Clubs, Diamonds, Hearts, Spades)
public class SuitComparator implements Comparator<Card> {
	public int compare(Card c1, Card c2) {
		return c1.getSuit().compareTo(c2.getSuit());
	}
}

