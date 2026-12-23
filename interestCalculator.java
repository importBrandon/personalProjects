import java.util.Scanner;

public class interestCalculator {
    public static void main(String[] args){
        // Compund interest calculator
        Scanner scanner = new Scanner(System.in);
        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Ingresa la cantidad inicial: ");
        principal = scanner.nextDouble();

        System.out.print("Ingresa la tasa (en %): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Ingresa el numero de veces que se capitaliza al año: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Ingresa los años: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);
        if(years == 1){
            System.out.printf("La cantidad despues de %d año es de $%,.2f", years, amount);
        }
        else{
            System.out.printf("La cantidad despues de %d años es de $%,.2f", years, amount);
        }
        scanner.close();
    }
}
