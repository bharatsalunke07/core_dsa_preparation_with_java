
import java.util.Arrays;

public class RemoveDuplicates {

    public static int removeDuplicates(int[] arr) {

        if (arr.length == 0) {
            return 0;
        }

        int i = 0;

        for (int j = 1; j < arr.length; j++) {

            if (arr[j] != arr[i]) {

                i++;

                arr[i] = arr[j];
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 3, 4, 4};

        int count = removeDuplicates(arr);

        System.out.println("Unique Count: " + count);

        System.out.println("Unique Elements: " +
                           Arrays.toString(
                               Arrays.copyOf(arr, count)
                           ));
    }
}
