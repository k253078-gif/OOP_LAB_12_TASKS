import java.util.*;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter sentence: ");
            String input = sc.nextLine();

            if (input == null || input.isEmpty()) {
                throw new Exception("Empty input!");
            }

            String[] words = input.split(" ");

            if (words.length < 2) {
                throw new Exception("Less than 2 words!");
            }

            System.out.println("Modified: " + input.toUpperCase());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}