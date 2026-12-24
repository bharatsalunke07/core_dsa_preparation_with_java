import java.util.*;

public class FirstNonRepeatingElement {
    public static void main(String[] args) {

        int[] arr = {4, 5, 1, 2, 1, 4, 5};

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(
                num,
                frequency.getOrDefault(num, 0) + 1
            );
        }

        boolean found = false;

        for (int num : arr) {
            if (frequency.get(num) == 1) {
                System.out.println(
                    "First non-repeating element: " + num
                );
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element found");
        }
    }
}