
public class MissingNumber {

    public static int findMissing(int[] arr, int n) {

        long expectedSum = (long) n * (n + 1) / 2;

        long actualSum = 0;

        for (int i = 0; i < arr.length; i++) {

            actualSum += arr[i];
        }

        return (int) (expectedSum - actualSum);
    }

    public static void main(String[] args) {

        int n = 5;

        int[] arr = {1, 2, 4, 5};

        int result = findMissing(arr, n);

        System.out.println("Missing Number: " + result);
    }
}
