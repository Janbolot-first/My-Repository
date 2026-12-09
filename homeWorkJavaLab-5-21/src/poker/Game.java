package poker;

import java.util.Scanner;

public class Game {
    private Deck deck;
    private Hand hand;
    private Scanner scanner;

    public Game() {
        deck = new Deck();
        deck.shuffle();
        hand = new Hand();
        scanner = new Scanner(System.in);
    }

    public void start() {
        for (int i = 0; i < 5; i++) {
            hand.addCard(deck.drawCard());
        }

        System.out.println("Ваши карты:");
        hand.printHand();

        System.out.println("Введите номера карт, которые вы хотите заменить через пробел.");
        System.out.println("Например, \"0 3 4\" заменят 0, 3 и 4 карты соответственно:");

        String line = scanner.nextLine().trim();
        if (!line.isEmpty()) {
            String[] parts = line.split("\\s+");
            for (int i = 0; i < parts.length; i++) {
                try {
                    int idx = Integer.parseInt(parts[i]);
                    if (idx >= 0 && idx < hand.getCards().size()) {
                        Card newCard = deck.drawCard();
                        if (newCard != null) {
                            hand.replaceCard(idx, newCard);
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Неверный номер: " + parts[i]);
                }
            }
        }

        System.out.println("\nИтоговые карты:");
        hand.printHand();
    }
}