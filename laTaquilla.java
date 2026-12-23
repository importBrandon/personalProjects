import java.util.Scanner;

public class laTaquilla {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int edad;
        boolean diaFestivo;

        System.out.println("Bienvenido al parque de diversiones!");
        System.out.print("Cual es tu edad? ");
        edad = scanner.nextInt();

        if(edad < 5){
            System.out.println("Puedes entrar gratis!");
        }
        else{
            System.out.print("Hoy es dia festivo? (true/false) ");
            diaFestivo = scanner.nextBoolean();

            if(diaFestivo){
                System.out.println("Hoy la entrada te cuesta $100!");
            }
            else{
                System.out.println("Hoy la entrada te cuesta $150");
            }
        }
        scanner.close();
    }
}
