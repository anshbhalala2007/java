import java.util.*; 
 
public class WordFrequency { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        Map<String, Integer> wordCount = new HashMap<>(); 
 
        System.out.println("Enter text (end input with an empty line):"); 
        while (true) { 
            String line = sc.nextLine(); 
            if (line.isEmpty()) break; 
            String[] words = line.toLowerCase().split("\\W+"); 
            for (String word : words) { 
                if (word.isEmpty()) continue; 
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1); 
            } 
        } 
 
        List<Map.Entry<String, Integer>> list = new ArrayList<>(wordCount.entrySet()); 
        list.sort((a, b) -> b.getValue().compareTo(a.getValue())); 
 
        System.out.println("Top 10 most frequent words:"); 
        for (int i = 0; i < Math.min(10, list.size()); i++) { 
            Map.Entry<String, Integer> entry = list.get(i); 
            System.out.println(entry.getKey() + ": " + entry.getValue()); 
        }
        System.out.println("\n\n");
        System.out.println("24CE017-Kavya "); 
    } 
} 