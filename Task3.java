import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            String a = sc.nextLine();

            System.out.print("Enter second number: ");
            String b = sc.nextLine();

            if (a.isEmpty() || b.isEmpty()) {
                throw new Exception("Empty input!");
            }

            double x = Double.parseDouble(a);
            double y = Double.parseDouble(b);

            if (y == 0) {
                throw new ArithmeticException("Divide by zero!");
            }

            System.out.println("Result: " + (x / y));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}