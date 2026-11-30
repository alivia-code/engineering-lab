import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Beginner Java utility demonstrating string manipulation,
 * character normalization, and frequency counting with LinkedHashMap.
 */
public class StringAnalyzer {

    /**
     * Reverses the order of words in a sentence, collapsing extra whitespace.
     */
    public static String reverseWords(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        String[] words = input.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) {
                reversed.append(' ');
            }
        }
        return reversed.toString();
    }

    /**
     * Checks whether a string is a palindrome ignoring case and non-alphanumeric characters.
     */
    public static boolean isPalindromeIgnoreCaseAndPunctuation(String input) {
        if (input == null) {
            return false;
        }
        int left = 0;
        int right = input.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(input.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(input.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(input.charAt(left)) != Character.toLowerCase(input.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Counts the frequency of each character in insertion order.
     */
    public static Map<Character, Integer> countCharacterFrequency(String input) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        if (input == null || input.isEmpty()) {
            return counts;
        }
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }
        return counts;
    }

    public static void main(String[] args) {
        String sample = "  Java   daily   practice  ";
        System.out.println("Original:       \"" + sample + "\"");
        System.out.println("Reversed words: \"" + reverseWords(sample) + "\"");
        System.out.println("Palindrome?     " + isPalindromeIgnoreCaseAndPunctuation("A man, a plan, a canal: Panama"));
        System.out.println("Frequencies:    " + countCharacterFrequency("engineering"));
    }
}
