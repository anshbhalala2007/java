import java.util.*;

public class PatternScanner {

    public static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i++] = 0;
                }
            }
        }
        return lps;
    }

    public static List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();
        int[] lps = buildLPS(pattern);
        int i = 0, j = 0;

        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                occurrences.add(i - j); 
                j = lps[j - 1];
            } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0)
                    j = lps[j - 1];
                else
                    i++;
            }
        }
        return occurrences;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the text (up to 10^6 characters):");
        String text = sc.nextLine();

        System.out.println("Enter the pattern to search:");
        String pattern = sc.nextLine();

        if (text.contains(pattern)) {
            System.out.println("Basic string match: Pattern is present.");
        } else {
            System.out.println("Basic string match: Pattern is not present.");
        }

        long startTime = System.nanoTime();
        List<Integer> result = kmpSearch(text, pattern);
        long endTime = System.nanoTime();

        System.out.println("Pattern found at indices: " + result);
        System.out.println("Total occurrences: " + result.size());
        System.out.println("Time taken for KMP search: " + (endTime - startTime) + " nanoseconds");
        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
        sc.close();
    }
}



