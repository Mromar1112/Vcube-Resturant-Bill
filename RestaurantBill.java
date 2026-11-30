
import java.util.Scanner;

public class RestaurantBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, quantity;
        double total = 0;
        String items = "";

        System.out.println("==============================");
        System.out.println("       WELCOME TO FOOD HUB");
        System.out.println("==============================");

        System.out.println("1. Burger       - Rs.120");
        System.out.println("2. Pizza        - Rs.250");
        System.out.println("3. Sandwich     - Rs.100");
        System.out.println("4. French Fries - Rs.80");
        System.out.println("5. Coffee       - Rs.60");
        System.out.println("6. Exit");

        while (true) {

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            if (choice == 6) {
                break;
            }

            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice!");
                continue;
            }

            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Invalid quantity!");
                continue;
            }

            switch (choice) {

                case 1:
                    total += 120 * quantity;
                    items += "Burger x " + quantity + "\n";
                    System.out.println("Burger added!");
                    break;

                case 2:
                    total += 250 * quantity;
                    items += "Pizza x " + quantity + "\n";
                    System.out.println("Pizza added!");
                    break;

                case 3:
                    total += 100 * quantity;
                    items += "Sandwich x " + quantity + "\n";
                    System.out.println("Sandwich added!");
                    break;

                case 4:
                    total += 80 * quantity;
                    items += "French Fries x " + quantity + "\n";
                    System.out.println("French Fries added!");
                    break;

                case 5:
                    total += 60 * quantity;
                    items += "Coffee x " + quantity + "\n";
                    System.out.println("Coffee added!");
                    break;
            }
        }

        double gst = total * 0.05;
        double finalBill = total + gst;

        System.out.println("\n==============================");
        System.out.println("          FINAL BILL");
        System.out.println("==============================");

        System.out.println("Ordered Items:");
        System.out.println(items);

        System.out.println("Food Amount : Rs." + total);
        System.out.println("GST (5%)    : Rs." + gst);
        System.out.println("------------------------------");
        System.out.println("Total Bill  : Rs." + finalBill);

        System.out.println("==============================");
        System.out.println("    THANK YOU! VISIT AGAIN");
        System.out.println("==============================");

        sc.close();
    }
}
