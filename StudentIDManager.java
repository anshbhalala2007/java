import java.util.*; 
 
public class StudentIDManager { 
    static HashSet<String> hashSet = new HashSet<>(); 
    static LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>(); 
    static TreeSet<String> treeSet = new TreeSet<>(); 
    static Scanner sc = new Scanner(System.in); 
 
    public static void main(String[] args) { 
        int choice; 
        do { 
            System.out.println("\n--- Student ID Manager ---"); 
            System.out.println("1. Add Student ID"); 
            System.out.println("2. Remove Student ID"); 
            System.out.println("3. Check if ID exists"); 
            System.out.println("4. Display all IDs"); 
            System.out.println("5. Exit"); 
            System.out.print("Enter your choice: "); 
            choice = sc.nextInt(); 
            sc.nextLine(); 
 
            switch (choice) { 
                case 1: addID(); break; 
                case 2: removeID(); break; 
                case 3: checkID(); break; 
                case 4: displayIDs(); break; 
                case 5: System.out.println("Exiting..."); break; 
                default: System.out.println("Invalid choice!"); break; 
            } 
        } while (choice != 5); 
    } 
 
    static void addID() { 
        System.out.print("Enter Student ID to add: "); 
        String id = sc.nextLine(); 
        if (hashSet.add(id)) { 
            linkedHashSet.add(id); 
            treeSet.add(id); 
            System.out.println("ID added successfully."); 
        } else { 
            System.out.println("ID already exists."); 
        } 
    } 
 
    static void removeID() { 
        System.out.print("Enter Student ID to remove: "); 
        String id = sc.nextLine(); 
        if (hashSet.remove(id)) { 
            linkedHashSet.remove(id); 
            treeSet.remove(id); 
            System.out.println("ID removed successfully."); 
        } else { 
            System.out.println("ID not found."); 
        } 
    } 
 
    static void checkID() { 
        System.out.print("Enter Student ID to check: "); 
        String id = sc.nextLine(); 
        if (hashSet.contains(id)) { 
            System.out.println("ID exists."); 
        } else { 
            System.out.println("ID does not exist."); 
        } 
    } 
 
    static void displayIDs() { 
        System.out.println("\nHashSet (Unordered): " + hashSet); 
        System.out.println("TreeSet (Sorted): " + treeSet); 
        System.out.println("LinkedHashSet (Insertion Order): " + linkedHashSet); 

        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    } 
}