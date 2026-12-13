package cards;

public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();
        System.out.println("В колоде карт: " + deck.size());

        // "Сторонняя структура" - рука игрока (обычный массив)
        Card[] hand = new Card[5];
        for (int i = 0; i < hand.length; i++) {
            hand[i] = deck.deal();
        }

        System.out.println("Рука игрока:");
        for (int i = 0; i < hand.length; i++) {
            System.out.println("  " + hand[i]);
        }
        System.out.println("В колоде карт: " + deck.size());

        // Возвращаем первую карту из руки в колоду
        Card c = hand[0];
        deck.returnCard(c);
        hand[0] = null; // из руки карта ушла
        System.out.println("Вернули " + c + ", в колоде карт: " + deck.size());

        // Пробуем вернуть ту же карту ещё раз - должна быть ошибка
        try {
            deck.returnCard(c);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
