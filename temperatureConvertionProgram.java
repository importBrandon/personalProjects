import java.util.Scanner;

public class temperatureConvertionProgram {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.print("Ingresa la temperatura a convertir: ");
        temp = scanner.nextDouble();

        System.out.print("Deseas convertir a Celcius o Fahrenheit: (C o F): ");
        unit = scanner.next().toUpperCase();

        newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 9 / 5) + 32;
        System.out.printf("%.1f°%s", newTemp, unit);
        scanner.close();
    }
}
