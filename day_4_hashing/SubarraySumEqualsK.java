import java.util.*;

public class SubarraySumEqualsK {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int k = 3;

        Map<Long, Integer> map = new HashMap<>();

        // Empty prefix sum
        map.put(0L, 1);

        long sum = 0;
        int count = 0;

        for (int num : arr) {

            sum += num;

            long required = sum - k;

            count += map.getOrDefault(required, 0);

            map.put(
                sum,
                map.getOrDefault(sum, 0) + 1
            );
        }

        System.out.println("Number of subarrays: " + count);
    }
}