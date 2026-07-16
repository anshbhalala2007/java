 // InventorySystem.java
import java.util.*;

// ------------------- Custom Exceptions -------------------

// Checked Exception (must be handled explicitly)
class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

// Unchecked Exception (may be handled, but not forced)
class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}

// ------------------- Product Class -------------------
class Product {
    private int id;
    private String name;
    private int quantity;

    public Product(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product{" + "id=" + id + ", name='" + name + '\'' + ", quantity=" + quantity + '}';
    }
}

// ------------------- Inventory Class -------------------
class Inventory {
    private Map<Integer, Product> products = new HashMap<>();

    // Add product initially
    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    // Purchase product (throws checked + unchecked)
    public void purchaseProduct(int productId, int quantityToPurchase)
            throws ProductNotFoundException {

        Product product = products.get(productId);

        if (product == null) {
            throw new ProductNotFoundException("Product with ID " + productId + " not found!");
        }

        if (quantityToPurchase > product.getQuantity()) {
            throw new InsufficientStockException("Not enough stock for product: " + product.getName());
        }

        product.setQuantity(product.getQuantity() - quantityToPurchase);
        System.out.println("Purchased " + quantityToPurchase + " of " + product.getName());
    }

    // Supplementary: Restock product
    public void restockProduct(int productId, int quantityToAdd) {
        if (quantityToAdd <= 0) {
            throw new IllegalArgumentException("Quantity to restock must be positive!");
        }

        Product product = products.get(productId);
        if (product != null) {
            product.setQuantity(product.getQuantity() + quantityToAdd);
            System.out.println("Restocked " + quantityToAdd + " of " + product.getName());
        }
    }

    // Display all products
    public void displayInventory() {
        System.out.println("---- Inventory ----");
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }
}

// ------------------- Main Class -------------------
public class InventorySystem {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        // Add initial products
        inventory.addProduct(new Product(101, "Laptop", 5));
        inventory.addProduct(new Product(102, "Phone", 10));
        inventory.addProduct(new Product(103, "Headphones", 2));

        inventory.displayInventory();

        // Case 1: Product exists, enough stock
        try {
            inventory.purchaseProduct(101, 2);  // Laptop purchase
        } catch (ProductNotFoundException e) {
            System.out.println("Handled Exception: " + e.getMessage());
        }

        // Case 2: Product does not exist (checked exception, must catch)
        try {
            inventory.purchaseProduct(999, 1); // Not found
        } catch (ProductNotFoundException e) {
            System.out.println("Handled Exception: " + e.getMessage());
        }

        // Case 3: Insufficient stock (unchecked, program may halt if not caught)
        try {
            inventory.purchaseProduct(103, 5); // More than available
        } catch (ProductNotFoundException e) {
            System.out.println("Handled Exception: " + e.getMessage());
        }

        // Supplementary: Restock product
        inventory.restockProduct(103, 10);
        inventory.displayInventory();

        // IllegalArgumentException demo
        try {
            inventory.restockProduct(102, -3); // Invalid restock
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
        
        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    
    }
}


