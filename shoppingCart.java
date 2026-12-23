import java.util.Scanner;

public class shoppingCart {
    public static void main(String[] args) {
        // Programa de carrito
        Scanner scanner = new Scanner(System.in);
        String item;
        double precio;
        int cantidad;
        String moneda = "$";
        double total;

        System.out.print("Que item quieres comprar: ");
        item = scanner.nextLine();

        System.out.print("Cual es el precio del articulo: ");
        precio = scanner.nextDouble();

        System.out.print("Cuantos quieres? ");
        cantidad = scanner.nextInt();

        total = precio * cantidad;

        System.out.println("Compraste " + cantidad + " " + item +"s");
        System.out.println("Tu total es de " + moneda + total);

        scanner.close();
    }
}
