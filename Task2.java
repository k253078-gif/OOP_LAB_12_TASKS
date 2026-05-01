import java.util.*;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number: ");
            String input = sc.nextLine();

            if (input == null || input.isEmpty()) {
                throw new Exception("Empty input!");
            }

            int n = Integer.parseInt(input);

            if (n < 0) {
                throw new Exception("Negative not allowed!");
            }

            long fact = 1;
            for (int i = 1; i <= n; i++) {
                fact *= i;

                if (fact < 0) {
                    throw new Exception("Overflow!");
                }
            }

            System.out.println("Factorial: " + fact);

        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}