import java.util.Scanner;

public class MovieTicketCalculator
 {
    public static void main(String[] args)
      {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.util.in);

        // Define the base price of a movie ticket
        double basePrice = 12.0;
        double finalPrice = basePrice;

        System.out.println("--- Welcome to the Movie Ticket Calculator ---");

        // 1. Get user age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        // 2. Get the day of the week
        System.out.print("Enter the day of the week (e.g., Monday, Wednesday, Sunday): ");
        String day = scanner.nextLine().trim();

        // 3. Conditional logic using if, else if, and else
        if (age < 5) 
        {
            // Toddlers get in for free
            finalPrice = 0.0;
            System.out.println("Category: Toddler (Free Entry)");
        } 
        else if (age >= 65)
        {
            // Senior citizen discount (50% off)
            finalPrice = basePrice * 0.5;
            System.out.println("Category: Senior Citizen (50% Discount)");
        } 
        else if (day.equalsIgnoreCase("Wednesday"))
        {
            // Mid-week special discount for standard viewers (25% off)
            finalPrice = basePrice * 0.75;
            System.out.println("Category: Mid-Week Special (25% Discount)");
        } 
        else {
            // Regular price applies if no other conditions are met
            finalPrice = basePrice;
            System.out.println("Category: Regular Pricing");
        }

        // 4. Output the final ticket price
        System.out.printf("Your final ticket price is: $%.2f\n", finalPrice);
        System.out.println("Enjoy your movie!");

        // Close the scanner
        scanner.close();
    }
} {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.util.in);

        // Define the base price of a movie ticket
        double basePrice = 12.0;
        double finalPrice = basePrice;

        System.out.println("--- Welcome to the Movie Ticket Calculator ---");

        // 1. Get user age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        // 2. Get the day of the week
        System.out.print("Enter the day of the week (e.g., Monday, Wednesday, Sunday): ");
        String day = scanner.nextLine().trim();

        // 3. Conditional logic using if, else if, and else
        if (age < 5) {
            // Toddlers get in for free
            finalPrice = 0.0;
            System.out.println("Category: Toddler (Free Entry)");
        } 
        else if (age >= 65) {
            // Senior citizen discount (50% off)
            finalPrice = basePrice * 0.5;
            System.out.println("Category: Senior Citizen (50% Discount)");
        } 
        else if (day.equalsIgnoreCase("Wednesday")) {
            // Mid-week special discount for standard viewers (25% off)
            finalPrice = basePrice * 0.75;
            System.out.println("Category: Mid-Week Special (25% Discount)");
        } 
        else
       {
            // Regular price applies if no other conditions are met
            finalPrice = basePrice;
            System.out.println("Category: Regular Pricing");
        }

        // 4. Output the final ticket price
        System.out.printf("Your final ticket price is: $%.2f\n", finalPrice);
        System.out.println("Enjoy your movie!");

        // Close the scanner
        scanner.close();
    }
}