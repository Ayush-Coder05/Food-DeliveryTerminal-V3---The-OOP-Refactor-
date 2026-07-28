import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, FoodItem> menu = new HashMap<>();
        menu.put(1, new FoodItem("Veg Pizza", 200));
        menu.put(2, new FoodItem("Burger", 120));
        menu.put(3, new FoodItem("Pasta", 150));
        menu.put(4, new FoodItem("Cold Drink", 50));

        ArrayList<Order> orders = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Food Ordering System ===");
            System.out.println("1. Place Order");
            System.out.println("2. View Bill");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Menu ---");
                    for (Map.Entry<Integer, FoodItem> entry : menu.entrySet()) {
                        System.out.println(entry.getKey() + ". " + entry.getValue());
                    }
                    System.out.print("Enter item number: ");
                    int itemNo = sc.nextInt();
                    if (menu.containsKey(itemNo)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        orders.add(new SimpleOrder(menu.get(itemNo), qty));
                        System.out.println("Added " + qty + " x " + menu.get(itemNo).getName());
                    } else {
                        System.out.println("Invalid item number!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Bill ---");
                    float grandTotal = 0;
                    for (Order order : orders) {
                        System.out.println(order);
                        grandTotal += order.calculateTotal();
                    }

                    if (grandTotal >= 500) {
                        float discountPercent = 10;
                        float discountAmount = grandTotal * discountPercent / 100;
                        System.out.println("10% Discount Applied: ₹" + discountAmount);
                        grandTotal -= discountAmount;
                    } else {
                        System.out.println("No discount (Bill less than ₹500).");
                    }

                    System.out.println("Grand Total = ₹" + grandTotal);
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}