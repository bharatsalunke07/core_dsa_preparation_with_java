
import java.util.HashMap;

public class FirstNonRepeatingCharacter {

    public static char findFirstNonRepeating(String str) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                return ch;
            }
        }

        return '\0';
    }

    public static void main(String[] args) {

        String str = "swiss";

        char result = findFirstNonRepeating(str);

        if (result == '\0') {

            System.out.println("No non-repeating character");

        } else {

            System.out.println("First Non-Repeating Character: " + result);
        }
    }
}
