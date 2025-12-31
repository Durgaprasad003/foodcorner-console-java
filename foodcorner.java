import java.util.Scanner;

public class foodcorner {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double totalAmount = 0;
        boolean continueOrder = true;

        System.out.println("Welcome to Food Corner");
        System.out.println("Special Festival Offers 2026");

        while (continueOrder) {

            System.out.println("\nCategories: starters | rice | gravy");
            System.out.print("Select category: ");
            String categoryName = input.next().toLowerCase();

            switch (categoryName) {

                case "starters":
                    System.out.print("Choose item (roll/pie/sandwich/pasta): ");
                    String starterItem = input.next().toLowerCase();

                    switch (starterItem) {
                        case "roll": totalAmount += 60; break;
                        case "pie": totalAmount += 180; break;
                        case "sandwich": totalAmount += 220; break;
                        case "pasta": totalAmount += 120; break;
                        default: System.out.println("Item not found");
                    }
                    break;

                case "rice":
                    System.out.print("Choose rice (herb/plain/spice): ");
                    String riceItem = input.next().toLowerCase();

                    switch (riceItem) {
                        case "herb": totalAmount += 340; break;
                        case "plain": totalAmount += 140; break;
                        case "spice": totalAmount += 420; break;
                        default: System.out.println("Item not found");
                    }
                    break;

                case "gravy":
                    System.out.print("Choose gravy (nut/cream/veg): ");
                    String gravyItem = input.next().toLowerCase();

                    switch (gravyItem) {
                        case "nut": totalAmount += 260; break;
                        case "cream": totalAmount += 300; break;
                        case "veg": totalAmount += 190; break;
                        default: System.out.println("Item not found");
                    }
                    break;

                default:
                    System.out.println("Wrong category");
            }

            System.out.print("Do you want to order again? (yes/no): ");
            String reply = input.next().toLowerCase();

            if (reply.equals("no")) {
                continueOrder = false;
            }
        }

        System.out.println("\nFinal bill amount: " + totalAmount);
        System.out.println("Thanks for coming!");

        input.close();
    }
}
