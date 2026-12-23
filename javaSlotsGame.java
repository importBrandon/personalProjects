import java.util.Scanner;
import java.util.Random;

public class javaSlotsGame {

    public static void main(String[] args){
        // Java slots game

        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain = "Y";

        System.out.println("************************");
        System.out.println(" Welcome to Java slots! ");
        System.out.println("Symbols: 🍒 🍉 🍋 🔔 ⭐");
        System.out.println("************************");

        while(balance > 0) {
            System.out.printf("Balance: %d\n", balance);
            System.out.print("Enter your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            // Check valid input
            if (bet <= 0) {
                System.out.println("Bet amount must be greater than zero.");
                continue;
            }
            else if (bet > balance) {
                System.out.println("Bet amount can't be greater than balance.");
                continue;
            }
            else {
                balance -= bet;
            }

            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);

            // Checking payout amount
            if (payout > 0) {
                System.out.printf("You won $%d!\n", payout);
                balance += payout;
            } else {
                System.out.println("Sorry you lost this time.");
            }
            System.out.print("Do you want to play again?: ");
            playAgain = scanner.nextLine().toUpperCase();

            if(!playAgain.equals("Y")){
                break;
            }
        }
        System.out.println("Thank you for playing!");
        System.out.printf("Final balance: %d", balance);

        scanner.close();
        // exit message
    }
    // Methods
    static String[] spinRow(){
        Random random = new Random();
        String[] row = new String[3];
        String[] symbols = {"🍒", "🍉", "🍋", "🔔", "⭐"};

        // Getting the results
        for(int i = 0; i < 3; i++){
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;
    }
    static void printRow(String[] row){
        System.out.println("*************");
        System.out.println(String.join(" | ", row));
        System.out.println("*************");
    }
    static int getPayout(String[] row, int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "⭐" -> bet * 20;
                default -> 0;
            };
        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 10;
                default -> 0;
            };
        }
        return 0;
    }
}
