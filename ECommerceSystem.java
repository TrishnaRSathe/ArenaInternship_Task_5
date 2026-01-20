import java.util.*;

public class ECommerceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Product> products = new ArrayList<>();
        ShoppingCart cart = new ShoppingCart();

        products.add(new ElectronicsProduct(
                "E001", "Smartphone X", 50000,
                "Latest smartphone with 5G", 50,
                "TechBrand", 24));

        products.add(new ClothingProduct(
                "C001", "Cotton T-Shirt", 1200,
                "100% Cotton T-Shirt", 100,
                "M", "Blue", "Cotton"));

        products.add(new BookProduct(
                "B001", "Java Programming", 800,
                "Learn Java from scratch", 75,
                "John Doe", "978-3-16-148410-0", 400));

        while (true) {
            System.out.println("\n=== E-COMMERCE SYSTEM ===");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (Product p : products) p.displayInfo();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    String id = sc.next();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    for (Product p : products)
                        if (p.getId().equals(id))
                            cart.addItem(p, qty);
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    Order order = new Order(cart);
                    order.displayOrder();
                    return;

                case 5:
                    return;
            }
        }
    }
}

