
import java.util.*;

public class PalindromeHighlighter {

    // Utility to clean string: remove punctuation and lowercase
    public static String cleanText(String text) {
        return text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    // Check if a string is a palindrome
    public static boolean isPalindrome(String text) {
        String cleaned = cleanText(text);
        return cleaned.length() > 1 && cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    // Highlight palindrome words
    public static String highlightPalindromeWords(String paragraph) {
        String[] words = paragraph.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (isPalindrome(word)) {
                result.append("**").append(word).append("**").append(" ");
            } else {
                result.append(word).append(" ");
            }
        }

        return result.toString().trim();
    }

    // Highlight palindrome sentences
    public static String highlightPalindromeSentences(String paragraph) {
        String[] sentences = paragraph.split("(?<=[.!?])\\s*");
        StringBuilder result = new StringBuilder();

        for (String sentence : sentences) {
            if (isPalindrome(sentence)) {
                result.append("**").append(sentence.trim()).append("** ").append(" ");
            } else {
                result.append(sentence.trim()).append(" ");
            }
        }

        return result.toString().trim();
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a paragraph:");
        String paragraph = sc.nextLine(); // Read a single line of input

        System.out.println("\n--- Highlighted Palindrome Words ---");
        System.out.println(highlightPalindromeWords(paragraph));

        System.out.println("\n--- Highlighted Palindrome Sentences ---");
        System.out.println(highlightPalindromeSentences(paragraph));
        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
        sc.close();
    }
}



