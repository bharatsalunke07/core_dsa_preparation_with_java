import java.util.*;

public class GenerateSubsets {

    public static void generate(
            int[] arr,
            int index,
            List<Integer> current) {

        // Base case
        if (index == arr.length) {
            System.out.println(current);
            return;
        }

        // Choice 1: Include current element
        current.add(arr[index]);

        generate(arr, index + 1, current);

        // Backtrack: Remove current element
        current.remove(current.size() - 1);

        // Choice 2: Exclude current element
        generate(arr, index + 1, current);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        List<Integer> current = new ArrayList<>();

        System.out.println("All subsets:");

        generate(arr, 0, current);
    }
}