import java.util.Scanner;
import java.util.Random;

public class rockPaperScissorsGame {

    public static void main(String[] args){

        // Rock, paper, Scissors game
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String userChoice;
        String computerChoice;
        String playAgain = "yes";

        System.out.println("Welcome to rock, paper, scissors game!");
        do {
            System.out.print("Choose an option (rock, paper, scissors): ");
            userChoice = scanner.nextLine().toLowerCase();

            if(!userChoice.equals("paper") &&
                    !userChoice.equals("rock") &&
                    !userChoice.equals("scissors")){
                System.out.println("Invalid option");
                continue;
            }

            computerChoice = choices[random.nextInt(3)];

            if (userChoice.equals("paper") && computerChoice.equals("rock") ||
                    userChoice.equals("rock") && computerChoice.equals("scissors") ||
                    userChoice.equals("scissors") && computerChoice.equals("paper")) {

                System.out.println("You win");
            }
            else if (userChoice.equals("paper") && computerChoice.equals("paper") ||
                    userChoice.equals("rock") && computerChoice.equals("rock") ||
                    userChoice.equals("scissors") && computerChoice.equals("scissors")) {
                System.out.println("Its a tie!");
            }
            else {
                System.out.println("You loose!");
            }

            System.out.print("Do you want to play again?: ");
            playAgain = scanner.nextLine().toLowerCase();

        } while(playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
