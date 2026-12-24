import java.util.*;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // Start only at the beginning of a sequence
            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (current != Integer.MAX_VALUE
                        && set.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        System.out.println("Longest consecutive sequence length: "
                + longest);
    }
}