package OOPs.encapsulation;
import java.util.HashMap;
import java.util.Map;


class ShoppingCart {
    private Map<String, Double> items = new HashMap<>();
    private boolean discountApplied = false;
    private boolean isCheckedOut = false;

    public void addItem(String name, double price) {
        if (isCheckedOut) {
            System.out.println("Cannot modify a checked-out cart");
            return;
        }
        items.put(name, price);
    }

    public boolean applyDiscount(String code) {
        // Apply only once and only before checkout
        if (code.equals("SAVE10") && !discountApplied && !isCheckedOut) {
            discountApplied = true;
            return true;
        }
        return false;
    }

    public double getTotal() {
        double total = 0.0;

        for (double price : items.values()) {
            total += price;
        }

        if (discountApplied) {
            total = total * 0.9; // 10% discount
        }

        return Math.round(total * 100.0) / 100.0; // round to 2 decimals
    }

    public void checkout() {
        // Checkout only if cart has items
        if (!items.isEmpty() && !isCheckedOut) {
            isCheckedOut = true;
        }
    }
}

// Test
public class shoppingCartMain  {
    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop", 999.99);
        cart.addItem("Mouse", 29.99);

        System.out.println("Total: $" + cart.getTotal());

        System.out.println("Discount: " + cart.applyDiscount("SAVE10"));
        System.out.println("Total: $" + cart.getTotal());

        System.out.println("Discount: " + cart.applyDiscount("SAVE10"));

        cart.checkout();
        cart.addItem("Keyboard", 79.99); // rejected

        System.out.println("Total: $" + cart.getTotal());
    }
}