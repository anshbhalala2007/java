import java.util.ArrayList; 
import java.util.List; 
 
 
interface Sellable { 
    double getPrice(); 
    String getName(); 
} 
 
class Electronics implements Sellable { 
    private String name; 
    private double price; 
 
    public Electronics(String name, double price) { 
        this.name = name; 
        this.price = price; 
    } 
 
    @Override 
    public double getPrice() { 
        return price; 
    } 
 
    @Override 
    public String getName() { 
        return name; 
    } 
} 
 
class Clothing implements Sellable { 
    private String name; 
    private double price; 
 
    public Clothing(String name, double price) { 
        this.name = name; 
        this.price = price; 
    } 
 
    @Override 
    public double getPrice() { 
        return price; 
    } 
 
    @Override 
    public String getName() { 
        return name; 
    } 
} 
 
class Groceries implements Sellable { 
    private String name; 
    private double price; 
 
    public Groceries(String name, double price) { 
        this.name = name; 
        this.price = price; 
    } 
 
    @Override 
    public double getPrice() { 
        return price; 
    } 
 
    @Override 
    public String getName() { 
        return name; 
    } 
} 
class InventoryItem<T extends Sellable> { 
    private List<T> items; 
 
    public InventoryItem() { 
        items = new ArrayList<>(); 
    } 
 
    public void addItem(T item) { 
        items.add(item); 
    } 
 
    public void updateItem(int index, T newItem) { 
        if (index >= 0 && index < items.size()) { 
            items.set(index, newItem); 
        } else { 
            System.out.println("Invalid index."); 
        } 
    } 
 
    public void deleteItem(int index) { 
        if (index >= 0 && index < items.size()) { 
            items.remove(index); 
        } else { 
            System.out.println("Invalid index."); 
        } 
    } 
 
    public List<T> getItems() { 
        return items; 
    } 
} 
         
 
class InventoryUtils { 
    public static double calculateTotalValue(List<? extends Sellable> items) { 
        double total = 0; 
        for (Sellable item : items) { 
            total += item.getPrice(); 
        } 
        return total; 
    } 
} 
 
public class Main { 
    public static void main(String[] args) { 
     
        InventoryItem<Electronics> electronicsInventory = new InventoryItem<>(); 
        electronicsInventory.addItem(new Electronics("Laptop", 1200.00)); 
        electronicsInventory.addItem(new Electronics("Smartphone", 800.00)); 
 
        InventoryItem<Clothing> clothingInventory = new InventoryItem<>(); 
        clothingInventory.addItem(new Clothing("Jeans", 40.00)); 
        clothingInventory.addItem(new Clothing("Jacket", 100.00)); 
 
        InventoryItem<Groceries> groceriesInventory = new InventoryItem<>(); 
        groceriesInventory.addItem(new Groceries("Apple", 1.00)); 
        groceriesInventory.addItem(new Groceries("Milk", 2.50)); 
 
        clothingInventory.updateItem(0, new Clothing("T-Shirt", 25.00)); 
 
        groceriesInventory.deleteItem(1); 
 
        System.out.println("Total Electronics value: $" + 
InventoryUtils.calculateTotalValue(electronicsInventory.getItems())); 
        System.out.println("Total Clothing value: $" + 
InventoryUtils.calculateTotalValue(clothingInventory.getItems())); 
        System.out.println("Total Groceries value: $" + 
InventoryUtils.calculateTotalValue(groceriesInventory.getItems())); 
 
 
        System.out.println("\nNote: Cannot create generic arrays in Java due to type erasure limitations."); 

        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    } 
} 