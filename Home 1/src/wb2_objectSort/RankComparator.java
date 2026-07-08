package wb2_objectSort;

import java.util.Comparator;

//Sort by rank
public class RankComparator implements Comparator<Card> {
	
	public int compare(Card c1, Card c2) {
		return Integer.compare(c1.getRank(), c2.getRank());
	}
}

