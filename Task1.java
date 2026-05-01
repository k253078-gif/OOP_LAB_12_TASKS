import java.util.*;

public class Task1 {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("10", "20", "abc", "30");

        if (list == null || list.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }

        int sum = 0, count = 0;

        for (String s : list) {
            try {
                int num = Integer.parseInt(s);
                sum += num;
                count++;
            } catch (NumberFormatException e) {
                System.out.println("Invalid skipped: " + s);
            }
        }

        if (count == 0) {
            System.out.println("No valid integers!");
        } else {
            System.out.println("Average: " + (sum / count));
        }
    }
}