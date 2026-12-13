package cards;

import java.util.Random;

public class Deck {
    private Card[] cards = new Card[52];
    private int count = 0; // сколько карт сейчас в колоде

    // Создаём полную колоду: 4 масти x 13 достоинств = 52 карты
    public Deck() {
        String[] suits = {"Червы", "Бубны", "Трефы", "Пики"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                cards[count] = new Card(suits[i], ranks[j]);
                count++;
            }
        }
    }

    // Перетасовка: идём с конца и меняем каждую карту
    // со случайной картой, стоящей левее (или с ней же)
    public void shuffle() {
        Random random = new Random();
        for (int i = count - 1; i > 0; i--) {
            int j = random.nextInt(i + 1); // случайное число от 0 до i
            Card temp = cards[i];
            cards[i] = cards[j];
            cards[j] = temp;
        }
    }

    // Сдача: карта ВЫХОДИТ из колоды и возвращается тому, кто вызвал метод
    public Card deal() {
        if (count == 0) {
            throw new IllegalStateException("Колода пуста");
        }
        count--;
        Card card = cards[count]; // верхняя карта
        cards[count] = null;      // в колоде её больше нет
        return card;
    }

    // Возврат карты с контролем дублирования
    public void returnCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Нельзя вернуть пустую карту");
        }
        // Проверяем все карты, которые сейчас лежат в колоде
        for (int i = 0; i < count; i++) {
            if (cards[i].isSame(card)) {
                throw new IllegalArgumentException("Карта " + card + " уже есть в колоде");
            }
        }
        cards[count] = card;
        count++;
    }

    public int size() {
        return count;
    }
}
