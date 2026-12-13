package cards;

// Одна карта: масть + достоинство
public class Card {
    private String suit;  // масть, например "Червы"
    private String rank;  // достоинство, например "A" или "10"

    public Card(String suit, String rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    // Проверка: это такая же карта 
    public boolean isSame(Card other) {
        return suit.equals(other.suit) && rank.equals(other.rank);
    }

    public String toString() {
        return rank + " " + suit;
    }
}
