import java.util.Scanner;

public class weightConverterProgram {
    public static void main(String[] args){

        // Weight converter program

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("Welcome to the weight conversion program");
        System.out.println("Option 1: lbs to kgs");
        System.out.println("Option 2: kgs to lbs");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.printf("%.2f lbs are %.2f kgs", weight, newWeight);
        }
        else if(choice == 2) {
            System.out.print("Enter the weight: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("%.2f kgs are %.2f lbs", weight, newWeight);
        }
        else{
            System.out.println("That option is not listed");
        }
        // message if the option is not listed
        scanner.close();
    }
}
