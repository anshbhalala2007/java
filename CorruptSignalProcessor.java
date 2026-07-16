import java.util.*;

public class CorruptSignalProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputLine = sc.nextLine();
        sc.close();

        String[] signals = inputLine.split("\\s+");
        int sum = 0;
        int corruptCount = 0;

        for (String signal : signals) {
            try {
                int value = Integer.parseInt(signal);
                if (value < 1 || value > 1000) {
                    throw new IllegalArgumentException("Out of range: " + value);
                }
                sum += value; // valid
            } catch (NumberFormatException e) {
                corruptCount++; // not an integer
            } catch (IllegalArgumentException e) {
                corruptCount++; // out-of-range number
            }
        }

        System.out.println(sum);
        System.out.println(corruptCount);

        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    }
}


