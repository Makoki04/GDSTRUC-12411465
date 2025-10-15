import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        CardStack deck = new CardStack();
        CardStack hand = new CardStack();
        CardStack discardPile = new CardStack();

        // 30 BALATRITO JOKERS

        deck.push(new Card("Blueprint"));
        deck.push(new Card("Brainstorm"));
        deck.push(new Card("Triboulet"));
        deck.push(new Card("Cavendish"));
        deck.push(new Card("Yorick"));
        deck.push(new Card("Perkeo"));
        deck.push(new Card("Invisible Joker"));
        deck.push(new Card("Hanging Chad"));
        deck.push(new Card("Hologram"));
        deck.push(new Card("Canio"));
        deck.push(new Card("Card Sharp"));
        deck.push(new Card("Photograph"));
        deck.push(new Card("Mail-In Rebate"));
        deck.push(new Card("Baseball Card"));
        deck.push(new Card("Burnt Joker"));
        deck.push(new Card("DNA"));
        deck.push(new Card("Bloodstone"));
        deck.push(new Card("Lucky Cat"));
        deck.push(new Card("Wee Joker"));
        deck.push(new Card("Sock and Buskin"));
        deck.push(new Card("Zany Joker"));
        deck.push(new Card("Crazy Joker"));
        deck.push(new Card("Droll Joker"));
        deck.push(new Card("Wily Joker"));
        deck.push(new Card("Four Fingers"));
        deck.push(new Card("Green Joker"));
        deck.push(new Card("Space Joker"));
        deck.push(new Card("Golden Joker"));
        deck.push(new Card("Fortune Teller"));
        deck.push(new Card("Rocket"));


        System.out.println("=== Card Drawing Game ===");

        // Main game loop
        while (!deck.isEmpty()) {
            int commandType = random.nextInt(3);
            int x = random.nextInt(5) + 1;

            switch (commandType) {
                case 0 -> { // Draw cards from deck
                    System.out.println("\nCommand: Draw " + x + " card(s)");
                    for (int i = 0; i < x; i++) {
                        if (!deck.isEmpty()) {
                            hand.push(deck.pop());
                        } else {
                            System.out.println("Deck is empty!");

                            break;
                        }
                    }
                }
                case 1 -> { // Discard cards
                    System.out.println("\nCommand: Discard " + x + " card(s)");
                    for (int i = 0; i < x; i++) {
                        if (!hand.isEmpty()) {
                            discardPile.push(hand.pop());
                        } else {
                            System.out.println("Hand is empty, cannot discard.");
                            break;
                        }
                    }
                }
                case 2 -> { // Get card from dicarded pile
                    System.out.println("\nCommand: Get " + x + " card(s) from discard pile");
                    for (int i = 0; i < x; i++) {
                        if (!discardPile.isEmpty()) {
                            hand.push(discardPile.pop());
                        } else {
                            System.out.println("Discard pile is empty!");
                            break;
                        }
                    }
                }
            }


            System.out.println("\nYour current hand:");
            if (hand.isEmpty()) System.out.println("[Empty]");
            else {
                for (Card c : hand.getCards()) {
                    System.out.print(c + " ");
                }
                System.out.println();
            }

            System.out.println("Deck remaining: " + deck.size());
            System.out.println("Discard pile size: " + discardPile.size());

            if (deck.isEmpty()) {
                System.out.println("\n--- Deck is empty! Game Over ---");
                break;
            }

            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
        }

        System.out.println("\nThanks for playing!");
    }
}