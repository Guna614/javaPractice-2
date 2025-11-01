package day4;
import java.util.*;

public class Activity9RockPaperScissors {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String playAgain;

        do {
            System.out.println("\nRock Paper Scissors");

            System.out.print("Player 1, enter your choice: ");
            String player1 = sc.nextLine().toLowerCase();

            System.out.print("Player 2, enter your choice: ");
            String player2 = sc.nextLine().toLowerCase();

            if (player1.equals(player2)) {
                System.out.println("It's a tie!");
            } else if ((player1.equals("rock") && player2.equals("scissors")) ||
                       (player1.equals("scissors") && player2.equals("paper")) ||
                       (player1.equals("paper") && player2.equals("rock"))) {
                System.out.println("Player 1 wins!");
            } else {
                System.out.println("Player 2 wins!");
            }

            System.out.print("Play again? (yes/no): ");
            playAgain = sc.nextLine().toLowerCase();

        } while (playAgain.equals("yes"));

        sc.close();
        System.out.println("Game Over. Thanks for playing!");
    }
}
