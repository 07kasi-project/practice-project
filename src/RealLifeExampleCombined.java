import java.util.List;
import java.util.Map;
import java.util.Set;

public class RealLifeExampleCombined {
    //Problem: A shopping cart storing product name, quantity and checking for duplicates.
    //You’d use:
    //
    //List for all product entries
    //
    //Set to track unique product names
    //
    //Map to store product → quantity
    public static void main(String[] args) {
        // Example usage of List, Set, and Map
        java.util.List<String> cart = new java.util.ArrayList<>();
        java.util.Set<String> uniqueProducts = new java.util.HashSet<>();
        java.util.Map<String, Integer> productQuantities = new java.util.HashMap<>();

        // Adding products to the cart
        addProduct(cart, uniqueProducts, productQuantities, "Apple", 2);
        addProduct(cart, uniqueProducts, productQuantities, "Banana", 3);
        addProduct(cart, uniqueProducts, productQuantities, "Apple", 1); // Duplicate product

        // Displaying the cart
        System.out.println("Cart: " + cart);
        System.out.println("Unique Products: " + uniqueProducts);
        System.out.println("Product Quantities: " + productQuantities);
    }

    private static void addProduct(List<String> cart, Set<String> uniqueProducts, Map<String, Integer> productQuantities, String apple, int i) {

    }
}
