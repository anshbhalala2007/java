import java.util.Scanner;

public class Calculator {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      try {

         System.out.print("Enter first number: ");
         double num1 = Double.parseDouble(sc.nextLine());
         System.out.print("Enter second number: ");
         double num2 = Double.parseDouble(sc.nextLine());
         System.out.print("Enter operator (+, -, *, /): ");
         char operator = sc.nextLine().charAt(0);
         double result;
         switch (operator) {
            case '+':
               result = num1 + num2;
               System.out.println("Result = " + result);
               break;
            case '-':
               result = num1 - num2;
               System.out.println("Result = " + result);
               break;
            case '*':
               result = num1 * num2;
               System.out.println("Result = " + result);
               break;
            case '/':
               if (num2 == 0) {
                  throw new ArithmeticException("Division by zero is not allowed.");
               }
               result = num1 / num2;
               System.out.println("Result = " + result);
               break;
            default:
               throw new IllegalArgumentException("Invalid operator entered: " + operator);
         }
      } catch (NumberFormatException e) {
         System.out.println("Error: Please enter valid numeric values.");
      } catch (ArithmeticException e) {
         System.out.println("Error: " + e.getMessage());
      } catch (IllegalArgumentException e) {
         System.out.println("Error: " + e.getMessage());
      } finally {
         System.out.println("Calculation finished.");
      }
        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
     
   }
}
