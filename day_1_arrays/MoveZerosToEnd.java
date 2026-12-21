
import java.util.Arrays;

public class MoveZerosToEnd {

    public static void moveZeros(int[] arr) {

        int position = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                arr[position] = arr[i];

                position++;
            }
        }

        while (position < arr.length) {

            arr[position] = 0;

            position++;
        }
    }

    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 3, 12};

        moveZeros(arr);

        System.out.println(Arrays.toString(arr));
    }
}
