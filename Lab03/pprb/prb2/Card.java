import java.util.Objects;

public class Card {
    private final String rank;
    private final String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || getClass() != otherObject.getClass()) {
            return false;
        }

        Card otherCard = (Card) otherObject;
        return Objects.equals(rank, otherCard.rank) && Objects.equals(suit, otherCard.suit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rank, suit);
    }
}
