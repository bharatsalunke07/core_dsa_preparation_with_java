
import java.util.HashSet;

public class LongestSubstring {

    public static int longestUniqueSubstring(String str) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {

                set.remove(str.charAt(left));

                left++;
            }

            set.add(ch);

            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String str = "abcabcbb";

        System.out.println(
            "Longest Substring Length: " +
            longestUniqueSubstring(str)
        );
    }
}
