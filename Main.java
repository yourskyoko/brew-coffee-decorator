import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Brewtiful Coffee!");
        System.out.println("Choose your base coffee:");
        System.out.println("1. Black Coffee (₱100)");
        System.out.println("2. Espresso (₱120)");

        Coffee order;
        System.out.print("Enter choice: ");
        int baseChoice = scanner.nextInt();

        if (baseChoice == 1) {
            order = new BlackCoffee();
        } else if (baseChoice == 2) {
            order = new Espresso();
        } else {
            System.out.println("Invalid choice, defaulting to Black Coffee.");
            order = new BlackCoffee();
        }

        System.out.println("\nChoose your add-ons:");
        System.out.println("1. Milk (₱25)");
        System.out.println("2. Caramel Syrup (₱40)");
        System.out.println("3. Sugar (₱10)");
        System.out.println("4. Whipped Cream (₱30)");
        System.out.println("5. Complete Order");

        boolean ordering = true;
        while (ordering) {
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    order = new Milk(order);
                    break;
                case 2:
                    order = new CaramelSyrup(order);
                    break;
                case 3:
                    order = new Sugar(order);
                    break;
                case 4:
                    order = new WhippedCream(order);
                    break;
                case 5:
                    ordering = false;
                    System.out.println("\nOrder Summary:");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }

        System.out.println("Order: " + order.getDescription());
        System.out.printf("Total Cost: ₱%.2f\n", order.getCost());

        scanner.close();
    }
}
