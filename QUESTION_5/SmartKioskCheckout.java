import java.util.Scanner;

public class SmartKioskCheckout {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== SMART KIOSK MENU =====");
        System.out.println("1. Data Bundle - UGX 5,000");
        System.out.println("2. Voice Combo - UGX 10,000");
        System.out.println("3. Fiber Top-Up - UGX 25,000");
        System.out.print("Select a package (1-3): ");

        int choice = input.nextInt();
        double packagePrice;
        String packageName;

        switch (choice) {
            case 1:
                packageName = "Data Bundle";
                packagePrice = 5000;
                break;
            case 2:
                packageName = "Voice Combo";
                packagePrice = 10000;
                break;
            case 3:
                packageName = "Fiber Top-Up";
                packagePrice = 25000;
                break;
            default:
                System.out.println("Invalid choice. Transaction cancelled.");
                input.close();
                return;
        }

        System.out.print("Are you a verified student? (true/false): ");
        boolean verifiedStudent = input.nextBoolean();

        System.out.print("Enter wallet balance (UGX): ");
        double walletBalance = input.nextDouble();

        double discount = 0.0;

        if (verifiedStudent) {
            if (packagePrice >= 10000) {
                discount = packagePrice * 0.12;
            }
        }

        double payableAmount = packagePrice - discount;

        System.out.println("\nSelected package: " + packageName);
        System.out.printf("Package price: UGX %.2f%n", packagePrice);
        System.out.printf("Discount: UGX %.2f%n", discount);
        System.out.printf("Amount payable: UGX %.2f%n", payableAmount);

        if (walletBalance >= payableAmount) {
            walletBalance = walletBalance - payableAmount;
            System.out.println("Payment successful.");
            System.out.printf("Remaining wallet balance: UGX %.2f%n", walletBalance);
        } else {
            System.out.println("Insufficient funds. Please top up your wallet.");
        }

        input.close();
    }
}
