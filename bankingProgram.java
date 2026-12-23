import java.util.Scanner;

public class bankingProgram{
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        // Java banking program

        double balance = 0;
        boolean isRunning = true;
        int userInput;

        while(isRunning){
            System.out.println("******************************");
            System.out.println("Bienvenido al sistema bancario");
            System.out.println("******************************");
            System.out.println("1. Mostrar balance");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
            System.out.println("******************************");
            userInput = scanner.nextInt();

            switch(userInput){
                case 1 -> showBalance(balance); // se envia la variable balance por que requiere
                                                // la informacion
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Opcion no valida.");
            }
        }
        System.out.println("Gracias por utilizar el sistema!, adios");
    }

    static void showBalance(double balance){
        System.out.printf("$%.2f\n", balance); // no regresa algo pero si recibe informacion
    }
    static double deposit(){
        double amount;
        System.out.print("Ingresa la cantidad a depositar: ");
        amount = scanner.nextDouble();
        if(amount < 0){
            System.out.println("No se puede ingresar un cantidad negativa.");
            return 0;
        }
        else {
            return amount;
        }
    }
    static double withdraw(double balance){
        double amount;
        System.out.print("Ingresa la cantidad a retirar: ");
        amount = scanner.nextDouble();
        if(amount > balance){
            System.out.println("No dispones de suficentes fondos.");
            return 0;
        }
        else{
            return amount;
        }
    }
}
