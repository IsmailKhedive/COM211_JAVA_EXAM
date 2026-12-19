public class TellerApp {
    public static void main(String[] args) {
        int qty = 4;
        double unitPrice = 12500.50;
        boolean isTaxable = true;
        String item = "Router";

        double totalCost = qty * unitPrice;

        System.out.println("Item: " + item);
        System.out.println("Quantity: " + qty);
        System.out.println("Unit Price: " + unitPrice);
        System.out.println("Taxable: " + isTaxable);
        System.out.printf("Total Cost: UGX %.2f%n", totalCost);
    }
}
