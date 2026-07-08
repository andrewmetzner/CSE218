package wb2_objectSort;

public class Card implements Comparable<Card> {
    private int rank; // 2-14 (11=J, 12=Q, 13=K, 14=A)
    private String suit; // Hearts, Spades, Diamonds, Clubs

    public Card(int rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRank() { return rank; }
    public String getSuit() { return suit; }

    @Override
    public int compareTo(Card other) {
        return Integer.compare(this.rank, other.rank);
    }

    @Override
    public String toString() {
        String r = String.valueOf(rank);
        if (rank == 11) r = "J";
        if (rank == 12) r = "Q";
        if (rank == 13) r = "K";
        if (rank == 14) r = "A";
        return r + "-" + suit;
    }
}