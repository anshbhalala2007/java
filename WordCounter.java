import java.util.*; 
 
public class WordCounter { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.println("Enter a paragraph:"); 
        String paragraph = sc.nextLine().toLowerCase(); 
 
        String[] words = paragraph.replaceAll("[^a-zA-Z0-9 ]", "").split("\\s+"); 
 
        Map<String, Integer> hashMap = new HashMap<>(); 
        for (String word : words) { 
            hashMap.put(word, hashMap.getOrDefault(word, 0) + 1); 
        } 
        System.out.println("\nWord count using HashMap:"); 
        System.out.println(hashMap); 
 
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>(); 
        for (String word : words) { 
            linkedHashMap.put(word, linkedHashMap.getOrDefault(word, 0) + 1); 
        } 
        System.out.println("\nWord count using LinkedHashMap:"); 
        System.out.println(linkedHashMap); 
 
        Map<String, Integer> treeMap = new TreeMap<>(); 
        for (String word : words) { 
            treeMap.put(word, treeMap.getOrDefault(word, 0) + 1); 
        } 
        System.out.println("\nWord count using TreeMap:"); 
        System.out.println(treeMap); 

        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    } 
} 