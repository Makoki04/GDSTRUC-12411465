import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        ArrayQueue queue = new ArrayQueue(10);
        int totalGames = 0;
        int playerCounter = 1;

        System.out.println("=== MATCHMAKING SYSTEM STARTED ===");

        while (totalGames < 10) {
            System.out.println("\nPress Enter to simulate next turn...");
            scanner.nextLine();

            int x = random.nextInt(7) + 1;
            System.out.println("Enqueuing " + x + " new players...");
            for (int i = 0; i < x; i++) {
                Player p = new Player("Player" + playerCounter++);
                queue.enqueue(p);
                System.out.println(p + " joined the queue.");
            }

            System.out.println("Players currently in queue: " + queue.size());

            if (queue.size() >= 5) {
                System.out.println("\n--- Starting Game " + (totalGames + 1) + " ---");
                System.out.println("Players in this match:");
                for (int i = 0; i < 5; i++) {
                    Player matched = queue.dequeue();
                    System.out.println("→ " + matched);
                }
                totalGames++;
                System.out.println("Game " + totalGames + " started successfully!");
            } else {
                System.out.println("Not enough players to start a game yet.");
            }
        }

        System.out.println("\n=== 10 Games have been successfully made! ===");
    }
}

