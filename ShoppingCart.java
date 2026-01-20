import java.util.*;

class ShoppingCart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
        System.out.println("✅ " + product.getName() + " added to cart!");
    }

    public void displayCart() {
        System.out.println("\n=== SHOPPING CART ===");
        double total = 0;
        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() +
                    " | Qty: " + item.getQuantity() +
                    " | Total: ₹" + item.getItemTotal());
            total += item.getItemTotal();
        }
        System.out.println("Total Amount: ₹" + total);
    }

    public double getTotalAmount() {
        double sum = 0;
        for (CartItem item : items) sum += item.getItemTotal();
        return sum;
    }
}

