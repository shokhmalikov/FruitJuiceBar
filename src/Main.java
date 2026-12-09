import java.util.*;
import juice.*;
import juicefactory.*;
import decorator.*;
import decorator.Enums.*;
import customization.*;
import payment.*;
import java.time.format.DateTimeFormatter;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final CustomizationService customizationService =
            new CustomizationService();

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       WELCOME TO FRESH JUICE BAR");
        System.out.println("====================================");

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Create an order");
            System.out.println("2. Exit");

            int choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    createOrder();
                    break;

                case 2:
                    running = false;
                    System.out.println("\nThank you for visiting Fresh Juice Bar!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    // ==================================
    // CREATE ORDER
    // ==================================

    private static void createOrder() {

        Order order = new Order();

        boolean addingJuices = true;

        while (addingJuices) {

            System.out.println("\n========== JUICE MENU ==========");

            System.out.printf("1. %-22s $%.2f%n", "Orange Juice", 5.50);
            System.out.printf("2. %-22s $%.2f%n", "Mango Juice", 6.50);
            System.out.printf("3. %-22s $%.2f%n", "Strawberry Juice", 5.80);
            System.out.printf("4. %-22s $%.2f%n", "Watermelon Juice", 4.50);
            System.out.printf("5. %-22s $%.2f%n", "Apple Juice", 4.80);

            int choice = readInt("Choose your juice: ");

            Juice juice;

            switch (choice) {

                case 1:
                    juice = new OrangeJuiceFactory().createJuice();
                    break;

                case 2:
                    juice = new MangoJuiceFactory().createJuice();
                    break;

                case 3:
                    juice = new StrawberryJuiceFactory().createJuice();
                    break;

                case 4:
                    juice = new WatermelonJuiceFactory().createJuice();
                    break;

                case 5:
                    juice = new AppleJuiceFactory().createJuice();
                    break;

                default:
                    System.out.println("Invalid juice selection.");
                    continue;
            }

            try {

                customizationService.validateJuice(juice);

            } catch (CustomizationException e) {

                System.out.println("Invalid juice: " + e.getMessage());
                continue;
            }

            System.out.println("\n========== SELECTION CONFIRMED ==========");
            System.out.println("Juice: " + juice.getName());

            System.out.printf(
                    "Base price per cup: $%.2f%n",
                    juice.getPrice()
            );

            int quantity = readInt("Enter quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                continue;
            }

            OrderItem item = new OrderItem(juice, quantity);

            order.addItem(item);

            // ==================================
            // JUICE CUSTOMIZATION
            // ==================================

            System.out.println("\n========== CUSTOMIZATION ==========");

            // SIZE

            JuiceSize size = chooseEnum(
                    "Choose size:",
                    JuiceSize.values()
            );

            try {

                customizationService.validateSize(size);

                Juice sizedJuice = new SizeDecorator(
                        item.getJuice(),
                        size
                );

                item.getCustomizationHistory().executeCommand(
                        new AddCustomizationCommand(item, sizedJuice)
                );

                // DISPLAY SIZE UPDATE

                displayCustomizationUpdate(
                        juice,
                        item,
                        "Size selected",
                        size,
                        null,
                        null
                );

            } catch (CustomizationException e) {

                System.out.println("Size error: " + e.getMessage());
                continue;
            }

            // ICE

            IceLevel ice = chooseEnum(
                    "Choose ice level:",
                    IceLevel.values()
            );

            try {

                customizationService.validateIceLevel(ice);

                Juice icedJuice = new IceDecorator(
                        item.getJuice(),
                        ice
                );

                item.getCustomizationHistory().executeCommand(
                        new AddCustomizationCommand(item, icedJuice)
                );

                // DISPLAY ICE UPDATE

                displayCustomizationUpdate(
                        juice,
                        item,
                        "Ice level selected",
                        size,
                        ice,
                        null
                );

            } catch (CustomizationException e) {

                System.out.println("Ice error: " + e.getMessage());
                continue;
            }

            // SWEETNESS

            SweetnessLevel sweetness = chooseEnum(
                    "Choose sweetness level:",
                    SweetnessLevel.values()
            );

            try {

                customizationService.validateSweetness(sweetness);

                Juice sweetenedJuice = new SweetnessDecorator(
                        item.getJuice(),
                        sweetness
                );

                item.getCustomizationHistory().executeCommand(
                        new AddCustomizationCommand(item, sweetenedJuice)
                );

                // DISPLAY SWEETNESS UPDATE

                displayCustomizationUpdate(
                        juice,
                        item,
                        "Sweetness selected",
                        size,
                        ice,
                        sweetness
                );

            } catch (CustomizationException e) {

                System.out.println("Sweetness error: " + e.getMessage());
                continue;
            }

            // ==================================
            // CUSTOMIZED JUICE SUMMARY
            // ==================================

            System.out.println("\n========== JUICE SUMMARY ==========");

            System.out.println("Juice: " + item.getJuice().getName());
            System.out.println("Description: " + item.getJuice().getDescription());
            System.out.println("Size: " + size);
            System.out.println("Ice: " + ice);
            System.out.println("Sweetness: " + sweetness);
            System.out.println("Quantity: " + item.getQuantity());

            System.out.printf(
                    "Subtotal: $%.2f%n",
                    item.getSubtotal()
            );

            // COMMAND PATTERN: UNDO

            System.out.println("\n1. Undo last customization");
            System.out.println("2. Keep customization");

            int undoChoice = readInt("Choose an option: ");

            if (undoChoice == 1) {

                item.getCustomizationHistory().undoLastCommand();

                System.out.println("Last customization undone.");

                System.out.println(
                        "Updated juice: " + item.getJuice().getName()
                );

                System.out.printf(
                        "Updated subtotal: %.2f%n",
                        item.getSubtotal()
                );
            }

            // ADD ANOTHER JUICE

            System.out.println("\n1. Add another juice");
            System.out.println("2. Proceed to checkout");

            int nextChoice = readInt("Choose an option: ");

            if (nextChoice != 1) {
                addingJuices = false;
            }
        }

        // ==================================
        // ORDER SUMMARY
        // ==================================

        System.out.println("\n========== ORDER SUMMARY ==========");

        System.out.println("Total items:");


        for (OrderItem item : order.getOrderItems()) {

            System.out.printf(
                    "%s x %d = $%.2f%n",
                    item.getJuice().getName(),
                    item.getQuantity(),
                    item.getSubtotal()
            );
        }


        double total = order.calculateTotal();

        System.out.printf(
                "\nTOTAL: $%.2f%n",
                total
        );

// ==================================
// ORDER CONFIRMATION
// ==================================

        System.out.println("\n========== ORDER CONFIRMATION ==========");
        System.out.println("1. Place the order");
        System.out.println("2. Cancel the order");

        int orderChoice;

        while (true) {

            orderChoice = readInt("Choose an option: ");

            if (orderChoice == 1 || orderChoice == 2) {
                break;
            }

            System.out.println("Invalid option. Please choose 1 or 2.");
        }

        if (orderChoice == 2) {

            System.out.println("\nYour order has been cancelled.");
            System.out.println("Returning to the main menu...");

            return;
        }


        // ==================================
        // PAYMENT
        // ==================================

        System.out.println("\n========== PAYMENT ==========");

        PaymentMethod method = chooseEnum(
                "Choose payment method:",
                PaymentMethod.values()
        );

        try {

            CheckoutService checkoutService = new CheckoutService();

            Payment payment = checkoutService.checkout(order, method);

            // ==================================
            // RECEIPT
            // ==================================

            System.out.println("\n====================================");
            System.out.println("          FRESH JUICE BAR");
            System.out.println("             RECEIPT");
            System.out.println("====================================");

            for (OrderItem item : order.getOrderItems()) {

                System.out.println(item.getJuice().getName());

                System.out.println(
                        "Quantity: " + item.getQuantity()
                );

                System.out.printf(
                        "Subtotal: $%.2f%n",
                        item.getSubtotal()
                );

                System.out.println("------------------------------------");
            }

            System.out.printf(
                    "Total: $%.2f%n",
                    payment.getAmount()
            );

            System.out.println(
                    "Payment method: " + payment.getPaymentMethod()
            );

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");

            System.out.println(
                    "Payment date: " + payment.getPaymentDate().format(formatter)
            );

            System.out.println(
                    "Payment status: " +
                            (payment.isSuccessful() ? "Successful" : "Unsuccessful")
            );

            System.out.println("====================================");
            System.out.println("     THANK YOU FOR YOUR ORDER!");
            System.out.println("====================================");

        } catch (RuntimeException e) {

            System.out.println("\nCheckout failed: " + e.getMessage());
        }
    }

    // ==================================
    // CUSTOMIZATION UPDATE NOTIFICATION
    // ==================================

    private static void displayCustomizationUpdate(
            Juice baseJuice,
            OrderItem item,
            String completedStep,
            JuiceSize size,
            IceLevel ice,
            SweetnessLevel sweetness
    ) {

        System.out.println("\n====================================");
        System.out.println("       CUSTOMIZATION UPDATED");
        System.out.println("====================================");

        System.out.println("Completed: " + completedStep);
        System.out.println("Juice: " + baseJuice.getName());

        if (size != null) {
            System.out.println("Size: " + size);
        }

        if (ice != null) {
            System.out.println("Ice: " + ice);
        }

        if (sweetness != null) {
            System.out.println("Sweetness: " + sweetness);
        }

        System.out.printf(
                "Price per cup: $%.2f%n",
                item.getJuice().getPrice()
        );

        System.out.println("Quantity: " + item.getQuantity());

        System.out.printf(
                "Item subtotal: $%.2f%n",
                item.getSubtotal()
        );

        System.out.println("====================================");
    }

    // ==================================
    // GENERIC ENUM SELECTION
    // ==================================

    private static <T extends Enum<T>> T chooseEnum(
            String message,
            T[] values
    ) {

        System.out.println("\n" + message);

        for (int i = 0; i < values.length; i++) {

            System.out.println(
                    (i + 1) + ". " + values[i]
            );
        }

        while (true) {

            int choice = readInt("Enter choice: ");

            if (choice >= 1 && choice <= values.length) {
                return values[choice - 1];
            }

            System.out.println("Invalid selection. Try again.");
        }
    }

    // ==================================
    // INPUT HELPERS
    // ==================================

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                double value = Double.parseDouble(
                        scanner.nextLine().trim()
                );

                if (value > 0) {
                    return value;
                }

                System.out.println("Price must be greater than zero.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid price.");
            }
        }
    }
}
