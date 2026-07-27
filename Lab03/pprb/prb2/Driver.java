public class Driver {
    public static void main(String[] args) {
        Card[] cards = new Card[4];
        int cardCount = 0;

        Card[] inputCards = {
            new Card("Ace", "Spades"),
            new Card("Queen", "Hearts"),
            new Card("Ace", "Spades"),
            new Card("Ten", "Clubs")
        };

        for (Card currentCard : inputCards) {
            boolean isDuplicate = false;

            for (int i = 0; i < cardCount; i++) {
                if (cards[i].equals(currentCard)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.out.println("Duplicate found: " + currentCard);
            } else {
                cards[cardCount] = currentCard;
                cardCount++;
            }
        }
    }
}
