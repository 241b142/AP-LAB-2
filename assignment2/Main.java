/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FoodItem pizza = new FoodItem("Pizza", 100);
        FoodItem sandwich = new FoodItem("Sandwich", 60);
        FoodItem coffee = new FoodItem("Coffee", 40);

        System.out.println("========================================");
        System.out.println(" UNIVERSITY CAFETERIA MANAGEMENT SYSTEM");
        System.out.println("========================================");

        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your balance: ₹");
        double balance = sc.nextDouble();

        System.out.println("\nSelect Customer Type:");
        System.out.println("1. Student");
        System.out.println("2. Faculty");

        System.out.print("Enter your choice: ");
        int customerChoice = sc.nextInt();

        Person person;

        if (customerChoice == 1) {
            person = new Student(name, balance);
        }
        else if (customerChoice == 2) {
            person = new Faculty(name, balance);
        }
        else {
            System.out.println("Invalid customer type.");
            sc.close();
            return;
        }

        System.out.println("\nAvailable Food Items:");
        System.out.println("1. Pizza    - ₹100");
        System.out.println("2. Sandwich - ₹60");
        System.out.println("3. Coffee   - ₹40");

        System.out.print("\nEnter food item choice: ");
        int foodChoice = sc.nextInt();

        FoodItem selectedItem;

        if (foodChoice == 1) {
            selectedItem = pizza;
        }
        else if (foodChoice == 2) {
            selectedItem = sandwich;
        }
        else if (foodChoice == 3) {
            selectedItem = coffee;
        }
        else {
            System.out.println("Invalid food item choice.");
            sc.close();
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        try {
            person.purchase(selectedItem, quantity);

            System.out.println("\nPurchase completed successfully!");

        }
        catch (InvalidQuantityException e) {
            System.out.println("\nError: " + e.getMessage());
        }
        catch (InsufficientBalanceException e) {
            System.out.println("\nError: " + e.getMessage());
        }
        catch (InvalidFoodItemException e) {
            System.out.println("\nError: " + e.getMessage());
        }


        sc.close();
    }
}