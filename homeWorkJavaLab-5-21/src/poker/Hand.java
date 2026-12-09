package poker;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public void replaceCard(int index, Card newCard) {
        if (index >= 0 && index < cards.size() && newCard != null) {
            cards.set(index, newCard);
        }
    }

    public void printHand() {
        for (int i = 0; i < cards.size(); i++) {
            System.out.printf("%4d ", i);
            if (i < cards.size() - 1) {
                System.out.print("|");
            }
        }
        System.out.println();

        for (int i = 0; i < cards.size(); i++) {
            System.out.printf("%4s ", cards.get(i).toString());
            if (i < cards.size() - 1) {
                System.out.print("|");
            }
        }
        System.out.println();
    }

    public ArrayList<Card> getCards() {
        return cards;
    }
}