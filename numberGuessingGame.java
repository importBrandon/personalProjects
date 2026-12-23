import java.util.Random;
import java.util.Scanner;

public class numberGuessingGame {
    public static void main(String[] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attemps = 0;
        int min = 1;
        int max = 10;
        int randomNumber = random.nextInt(min, max + 1);

        System.out.println("Bienvenido al juego de adivinanza!");
        System.out.printf("Ingresa un numero entre %d y %d\n", min, max);

        do{
            System.out.print("Numero: ");
            guess = scanner.nextInt();
            attemps++;

            if(guess < randomNumber){
                System.out.println("Un poco mas");
            }
            else if(guess > randomNumber){
                System.out.println("Un poco menos");
            }
            else{
                System.out.println("Adivinaste!");
                System.out.printf("Numero de intentos: %d", attemps);
            }

        }while(guess != randomNumber);
    }
}
