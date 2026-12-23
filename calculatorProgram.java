import java.util.Scanner;
public class calculatorProgram {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double num1;
        double num2;
        char operator;
        double result = 0;
        boolean validOperator = true;

        System.out.print("Ingresa un numero: ");
        num1 = scanner.nextDouble();

        System.out.print("Selecciona una operación: (+, -, *, /, ^) ");
        operator = scanner.next().charAt(0);

        System.out.print("Ingresa un segundo numero: ");
        num2 = scanner.nextDouble();

        switch(operator){
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num1 == 0){
                    System.out.print("No se puede divir entre cero.");
                    validOperator = false;
                }
                else if (num2 == 0){
                    System.out.print("No se puede dividir entre cero.");
                    validOperator = false;
                }
                else{
                    result = num1 / num2;
                }
            }
            case '^' -> result = Math.pow(num1, num2);
            default -> {
                System.out.print("Ese no es un operador valido.");
                validOperator = false;
            }
        }

        if(validOperator){
            System.out.print(result);
        }

        scanner.close();
    }
}
