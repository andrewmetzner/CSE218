package wb2_objectSort;

import java.util.Comparator;

//Advanced: Sort by Suit, then by Rank if suits are the same
public class SuitRankComparator implements Comparator<Card> {
	public int compare(Card c1, Card c2) {
		int suitCompare = c1.getSuit().compareTo(c2.getSuit());
		if (suitCompare == 0) {
			return Integer.compare(c1.getRank(), c2.getRank());
		}
		return suitCompare;
	}
}

