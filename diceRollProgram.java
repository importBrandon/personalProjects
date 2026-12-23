import java.util.Random;
import java.util.Scanner;

public class diceRollProgram {

    public static void main(String[] args){

        // Java dice roll program

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numbOfDice;
        int total = 0;

        System.out.print("Ingresa el numero de dados: ");
        numbOfDice = scanner.nextInt();

        if(numbOfDice > 0) {
            for (int i = 0; i < numbOfDice; i++) {
                int roll = random.nextInt(1, 7);
                numOfDie(roll);
                System.out.printf("Tiraste: %d\n", roll);
                total += roll;
            }
            System.out.printf("Total acumulado: %d", total);
        }
        else{
            System.out.print("El numero de dados no puede ser negativo.");
        }
    }
    static void numOfDie(int roll){
        String dice1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String dice2 = """
                 -------
                | ●     |
                |       |
                |     ● |
                 -------
                """;
        String dice3 = """
                 -------
                | ●     |
                |   ●   |
                |     ● |
                 -------
                """;
        String dice4 = """
                 -------
                | ●   ● |
                |       |
                | ●   ● |
                 -------
                """;
        String dice5 = """
                 -------
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
                """;
        String dice6 = """
                 -------
                | ●   ● |
                | ●   ● |
                | ●   ● |
                 -------
                """;
        switch(roll){
            case 1 -> System.out.print(dice1);
            case 2 -> System.out.print(dice2);
            case 3 -> System.out.print(dice3);
            case 4 -> System.out.print(dice4);
            case 5 -> System.out.print(dice5);
            case 6 -> System.out.print(dice6);
        }
    }
}
