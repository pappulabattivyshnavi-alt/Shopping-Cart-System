import java.util.Scanner;

public class ShoppingCartSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Name: ");
        String product = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (price <= 0 || quantity <= 0) {
            System.out.println("Invalid Input");
        } else {
            double total = price * quantity;

            System.out.println("Product: " + product);
            System.out.println("Total Bill: Rs. " + total);
        }

        sc.close();
    }
}
