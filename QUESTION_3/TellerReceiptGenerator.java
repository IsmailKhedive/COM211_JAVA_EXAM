import java.util.Scanner;

public class TellerReceiptGenerator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter customer's full name: ");
        String customerName = input.nextLine();

        System.out.print("Enter item description: ");
        String itemDescription = input.nextLine();

        System.out.print("Enter unit price (UGX): ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        double subtotal = unitPrice * quantity;
        double vat = subtotal * 0.18;
        double grandTotal = subtotal + vat;

        System.out.println("\n========== TELLER RECEIPT ==========");
        System.out.println("Customer:\t" + customerName);
        System.out.println("Item:\t\t" + itemDescription);
        System.out.printf("Unit Price:\tUGX %.2f%n", unitPrice);
        System.out.printf("Quantity:\t%d%n", quantity);
        System.out.printf("Subtotal:\tUGX %.2f%n", subtotal);
        System.out.printf("VAT (18%%):\tUGX %.2f%n", vat);
        System.out.printf("Grand Total:\tUGX %.2f%n", grandTotal);
        System.out.println("====================================");

        input.close();
    }
}
