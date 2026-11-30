import java.util.Map;
import java.util.Objects;

/**
 * Self-contained unit tests for StringAnalyzer (no external test framework required).
 */
public class StringAnalyzerTest {

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(message + " | expected: " + expected + ", actual: " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message + " | expected: true, actual: false");
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message + " | expected: false, actual: true");
        }
    }

    public static void main(String[] args) {
        // reverseWords tests
        assertEquals("practice daily Java", StringAnalyzer.reverseWords("  Java   daily   practice  "),
                "Should reverse words and collapse whitespace");
        assertEquals("", StringAnalyzer.reverseWords("   "), "Blank string should return empty");
        assertEquals("", StringAnalyzer.reverseWords(null), "Null string should return empty");

        // isPalindromeIgnoreCaseAndPunctuation tests
        assertTrue(StringAnalyzer.isPalindromeIgnoreCaseAndPunctuation("A man, a plan, a canal: Panama"),
                "Classic palindrome with punctuation should pass");
        assertTrue(StringAnalyzer.isPalindromeIgnoreCaseAndPunctuation(""),
                "Empty string should be treated as palindrome");
        assertFalse(StringAnalyzer.isPalindromeIgnoreCaseAndPunctuation("hello"),
                "Non-palindrome should return false");
        assertFalse(StringAnalyzer.isPalindromeIgnoreCaseAndPunctuation(null),
                "Null should return false");

        // countCharacterFrequency tests
        Map<Character, Integer> freq = StringAnalyzer.countCharacterFrequency("aab");
        assertEquals(2, freq.get('a'), "Frequency of 'a' should be 2");
        assertEquals(1, freq.get('b'), "Frequency of 'b' should be 1");
        assertTrue(StringAnalyzer.countCharacterFrequency("").isEmpty(),
                "Empty string should produce empty frequency map");

        System.out.println("All StringAnalyzerTest checks passed!");
    }
}
