package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link App}.
 *
 * <p>The tests aim for full branch/path coverage of every method in {@code App},
 * including happy paths, boundary values, and invalid input. Tests are grouped by
 * the method under test using {@link Nested} classes, and each test follows the
 * Arrange-Act-Assert structure.</p>
 *
 * <h2>Stated assumptions about undocumented behavior</h2>
 * <ul>
 *   <li><b>A1 (null inputs):</b> The Javadoc only documents thrown exceptions for
 *       {@code factorial}, {@code fibonacciUpTo}, and {@code average}. The remaining
 *       reference-type methods ({@code reverse}, {@code isPalindrome},
 *       {@code charFrequency}, {@code isAnagram}, {@code filterEvens},
 *       {@code mostCommonWord}) dereference their argument and therefore throw
 *       {@link NullPointerException} on {@code null}. We assert this as the
 *       <i>observed contract</i>.</li>
 *   <li><b>A2 (empty text):</b> {@code mostCommonWord("")} returns {@code ""} because
 *       {@code "".split("\\W+")} yields a single empty-string token. We do not assert
 *       on <i>tie</i> inputs, because {@code Collections.max} tie-breaking over a
 *       {@code HashMap} is not a documented, deterministic contract.</li>
 *   <li><b>A3 (overflow):</b> {@code add} and {@code factorial} return {@code int}.
 *       We assert Java's defined two's-complement wrap-around behavior rather than a
 *       mathematically "correct" value beyond the 32-bit range.</li>
 * </ul>
 */
@DisplayName("App utility method tests")
class AppTests {

    // ---------------------------------------------------------------------
    // add(int, int)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("add(int, int)")
    class AddTests {

        @Test
        @DisplayName("adds two positive numbers")
        void addsTwoPositiveNumbers() {
            // Arrange
            int a = 2, b = 3;
            // Act
            int result = App.add(a, b);
            // Assert
            assertEquals(5, result);
        }

        @Test
        @DisplayName("adds a positive and a negative number")
        void addsPositiveAndNegative() {
            // Arrange / Act
            int result = App.add(10, -4);
            // Assert
            assertEquals(6, result);
        }

        @Test
        @DisplayName("adding zero returns the other operand (identity)")
        void addingZeroIsIdentity() {
            // Arrange / Act / Assert
            assertEquals(7, App.add(7, 0));
            assertEquals(7, App.add(0, 7));
        }

        @Test
        @DisplayName("adds two negative numbers")
        void addsTwoNegatives() {
            assertEquals(-8, App.add(-3, -5));
        }

        @Test
        @DisplayName("overflow wraps around per two's-complement (A3)")
        void overflowWrapsAround() {
            // Arrange: MAX_VALUE + 1 wraps to MIN_VALUE in 32-bit int arithmetic
            // Act
            int result = App.add(Integer.MAX_VALUE, 1);
            // Assert
            assertEquals(Integer.MIN_VALUE, result);
        }
    }

    // ---------------------------------------------------------------------
    // isPrime(int)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("isPrime(int)")
    class IsPrimeTests {

        @Test
        @DisplayName("negative numbers are not prime (n < 2 branch)")
        void negativeIsNotPrime() {
            assertFalse(App.isPrime(-7));
        }

        @Test
        @DisplayName("zero and one are not prime (n < 2 branch)")
        void zeroAndOneAreNotPrime() {
            assertFalse(App.isPrime(0));
            assertFalse(App.isPrime(1));
        }

        @Test
        @DisplayName("two is prime (loop body never executes)")
        void twoIsPrime() {
            // Boundary: sqrt(2) < 2, so the for-loop does not run and returns true
            assertTrue(App.isPrime(2));
        }

        @Test
        @DisplayName("three is prime")
        void threeIsPrime() {
            assertTrue(App.isPrime(3));
        }

        @Test
        @DisplayName("a perfect square is not prime (n % i == 0 branch)")
        void perfectSquareIsNotPrime() {
            // 4 = 2*2 : boundary where i == sqrt(n) exactly
            assertFalse(App.isPrime(4));
            assertFalse(App.isPrime(9));
        }

        @Test
        @DisplayName("a composite odd number is not prime")
        void compositeOddIsNotPrime() {
            assertFalse(App.isPrime(15));
        }

        @Test
        @DisplayName("a large prime is prime (loop completes without a divisor)")
        void largePrimeIsPrime() {
            assertTrue(App.isPrime(7919));
        }

        @Test
        @DisplayName("a large composite is not prime")
        void largeCompositeIsNotPrime() {
            assertFalse(App.isPrime(7917)); // 7917 = 3 * 7 * 13 * 29
        }
    }

    // ---------------------------------------------------------------------
    // reverse(String)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("reverse(String)")
    class ReverseTests {

        @Test
        @DisplayName("reverses a normal string")
        void reversesNormalString() {
            assertEquals("cba", App.reverse("abc"));
        }

        @Test
        @DisplayName("empty string reverses to empty string (boundary)")
        void reversesEmptyString() {
            assertEquals("", App.reverse(""));
        }

        @Test
        @DisplayName("single character reverses to itself")
        void reversesSingleCharacter() {
            assertEquals("x", App.reverse("x"));
        }

        @Test
        @DisplayName("a palindrome reverses to itself (assertEquals on identical content)")
        void reversesPalindromeToItself() {
            assertEquals("level", App.reverse("level"));
        }

        @Test
        @DisplayName("reverse of a non-palindrome differs from the input")
        void reverseDiffersForNonPalindrome() {
            assertNotEquals("abc", App.reverse("abc"));
        }

        @Test
        @DisplayName("null input throws NullPointerException (A1)")
        void nullThrows() {
            assertThrows(NullPointerException.class, () -> App.reverse(null));
        }
    }

    // ---------------------------------------------------------------------
    // factorial(int)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("factorial(int)")
    class FactorialTests {

        @Test
        @DisplayName("factorial of zero is one (loop skipped, boundary)")
        void factorialOfZeroIsOne() {
            assertEquals(1, App.factorial(0));
        }

        @Test
        @DisplayName("factorial of one is one (loop skipped, boundary)")
        void factorialOfOneIsOne() {
            assertEquals(1, App.factorial(1));
        }

        @Test
        @DisplayName("factorial of a small positive number")
        void factorialOfFive() {
            assertEquals(120, App.factorial(5));
        }

        @Test
        @DisplayName("factorial of 12 is the largest value that fits in an int")
        void factorialOfTwelve() {
            // 12! = 479001600, still within Integer.MAX_VALUE
            assertEquals(479_001_600, App.factorial(12));
        }

        @Test
        @DisplayName("factorial of 13 overflows int silently (A3, documented boundary)")
        void factorialOfThirteenOverflows() {
            // 13! = 6227020800 which does not fit in int; Java wraps around.
            // We assert the defined wrapped value, not the mathematical one.
            assertEquals(1_932_053_504, App.factorial(13));
        }

        @Test
        @DisplayName("negative input throws IllegalArgumentException (documented)")
        void negativeThrows() {
            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> App.factorial(-1));
            assertEquals("Negative number", ex.getMessage());
        }
    }

    // ---------------------------------------------------------------------
    // isPalindrome(String)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("isPalindrome(String)")
    class IsPalindromeTests {

        @Test
        @DisplayName("a simple palindrome returns true")
        void simplePalindrome() {
            assertTrue(App.isPalindrome("racecar"));
        }

        @Test
        @DisplayName("ignores punctuation, spaces and case (true branch)")
        void ignoresPunctuationSpacesAndCase() {
            assertTrue(App.isPalindrome("A man, a plan, a canal: Panama"));
        }

        @Test
        @DisplayName("a non-palindrome returns false (false branch)")
        void nonPalindrome() {
            assertFalse(App.isPalindrome("hello"));
        }

        @Test
        @DisplayName("empty string is a palindrome (boundary)")
        void emptyStringIsPalindrome() {
            assertTrue(App.isPalindrome(""));
        }

        @Test
        @DisplayName("string of only punctuation cleans to empty and is a palindrome")
        void onlyPunctuationIsPalindrome() {
            // After cleaning, "!!!" becomes "" which equals its own reverse
            assertTrue(App.isPalindrome("!!!"));
        }

        @Test
        @DisplayName("mixed-case single-word palindrome returns true")
        void mixedCasePalindrome() {
            assertTrue(App.isPalindrome("Level"));
        }

        @Test
        @DisplayName("null input throws NullPointerException (A1)")
        void nullThrows() {
            assertThrows(NullPointerException.class, () -> App.isPalindrome(null));
        }
    }

    // ---------------------------------------------------------------------
    // fibonacciUpTo(int)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("fibonacciUpTo(int)")
    class FibonacciUpToTests {

        @Test
        @DisplayName("limit of zero yields a single-element list [0] (boundary)")
        void limitZero() {
            assertEquals(List.of(0), App.fibonacciUpTo(0));
        }

        @Test
        @DisplayName("limit of one includes both 1s: [0, 1, 1]")
        void limitOne() {
            assertEquals(List.of(0, 1, 1), App.fibonacciUpTo(1));
        }

        @Test
        @DisplayName("limit of ten yields all Fibonacci numbers up to and including the limit boundary")
        void limitTen() {
            // 13 > 10 so it is excluded; 8 <= 10 so it is included
            assertEquals(List.of(0, 1, 1, 2, 3, 5, 8), App.fibonacciUpTo(10));
        }

        @Test
        @DisplayName("limit exactly on a Fibonacci value includes that value (inclusive boundary)")
        void limitOnFibonacciValue() {
            // 13 is a Fibonacci number; a <= n is inclusive, so 13 must appear
            List<Integer> result = App.fibonacciUpTo(13);
            assertEquals(List.of(0, 1, 1, 2, 3, 5, 8, 13), result);
            assertNotNull(result);
        }

        @Test
        @DisplayName("negative input throws IllegalArgumentException (documented)")
        void negativeThrows() {
            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> App.fibonacciUpTo(-1));
            assertEquals("Negative input", ex.getMessage());
        }
    }

    // ---------------------------------------------------------------------
    // charFrequency(String)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("charFrequency(String)")
    class CharFrequencyTests {

        @Test
        @DisplayName("counts repeated characters (getOrDefault existing-key branch)")
        void countsRepeatedCharacters() {
            // Arrange / Act
            Map<Character, Integer> freq = App.charFrequency("banana");
            // Assert
            assertEquals(3, freq.get('a'));
            assertEquals(2, freq.get('n'));
            assertEquals(1, freq.get('b'));
        }

        @Test
        @DisplayName("empty string yields an empty map (loop never runs, boundary)")
        void emptyStringYieldsEmptyMap() {
            Map<Character, Integer> freq = App.charFrequency("");
            assertTrue(freq.isEmpty());
        }

        @Test
        @DisplayName("single character yields a map with count 1 (getOrDefault default branch)")
        void singleCharacter() {
            Map<Character, Integer> freq = App.charFrequency("z");
            assertEquals(1, freq.get('z'));
            assertEquals(1, freq.size());
        }

        @Test
        @DisplayName("spaces and distinct characters are counted, absent keys are null")
        void countsSpacesAndDistinctChars() {
            Map<Character, Integer> freq = App.charFrequency("a a");
            assertEquals(2, freq.get('a'));
            assertEquals(1, freq.get(' '));
            assertNull(freq.get('x')); // character never seen
        }

        @Test
        @DisplayName("null input throws NullPointerException (A1)")
        void nullThrows() {
            assertThrows(NullPointerException.class, () -> App.charFrequency(null));
        }
    }

    // ---------------------------------------------------------------------
    // isAnagram(String, String)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("isAnagram(String, String)")
    class IsAnagramTests {

        @Test
        @DisplayName("simple anagram returns true")
        void simpleAnagram() {
            assertTrue(App.isAnagram("listen", "silent"));
        }

        @Test
        @DisplayName("ignores whitespace and case (true branch)")
        void ignoresWhitespaceAndCase() {
            assertTrue(App.isAnagram("Dormitory", "Dirty Room"));
        }

        @Test
        @DisplayName("non-anagram of equal length returns false")
        void nonAnagramSameLength() {
            assertFalse(App.isAnagram("abc", "abd"));
        }

        @Test
        @DisplayName("strings of different length are not anagrams (false branch)")
        void differentLengthIsNotAnagram() {
            assertFalse(App.isAnagram("abc", "ab"));
        }

        @Test
        @DisplayName("two empty strings are anagrams (boundary, true branch)")
        void twoEmptyStringsAreAnagrams() {
            assertTrue(App.isAnagram("", ""));
        }

        @Test
        @DisplayName("null first argument throws NullPointerException (A1)")
        void nullFirstThrows() {
            assertThrows(NullPointerException.class, () -> App.isAnagram(null, "abc"));
        }

        @Test
        @DisplayName("null second argument throws NullPointerException (A1)")
        void nullSecondThrows() {
            assertThrows(NullPointerException.class, () -> App.isAnagram("abc", null));
        }
    }

    // ---------------------------------------------------------------------
    // average(int[])
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("average(int[])")
    class AverageTests {

        @Test
        @DisplayName("average of several numbers")
        void averageOfSeveralNumbers() {
            // Arrange
            int[] arr = {2, 4, 6};
            // Act
            double result = App.average(arr);
            // Assert
            assertEquals(4.0, result, 1e-9);
        }

        @Test
        @DisplayName("single-element array returns that element (boundary)")
        void singleElement() {
            assertEquals(42.0, App.average(new int[] {42}), 1e-9);
        }

        @Test
        @DisplayName("handles negatives and produces a non-integer average")
        void handlesNegativesAndFraction() {
            // (-1 + 2) / 2 = 0.5
            assertEquals(0.5, App.average(new int[] {-1, 2}), 1e-9);
        }

        @Test
        @DisplayName("empty array throws IllegalArgumentException (documented)")
        void emptyArrayThrows() {
            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> App.average(new int[] {}));
            assertEquals("Empty array", ex.getMessage());
        }
    }

    // ---------------------------------------------------------------------
    // filterEvens(List<Integer>)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("filterEvens(List<Integer>)")
    class FilterEvensTests {

        @Test
        @DisplayName("keeps only even numbers from a mixed list (both branches)")
        void keepsOnlyEvens() {
            List<Integer> result = App.filterEvens(List.of(1, 2, 3, 4, 5, 6));
            assertEquals(List.of(2, 4, 6), result);
        }

        @Test
        @DisplayName("empty list yields empty list (loop never runs, boundary)")
        void emptyListYieldsEmpty() {
            List<Integer> result = App.filterEvens(List.of());
            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("all-odd list yields empty list (false branch only)")
        void allOddYieldsEmpty() {
            assertTrue(App.filterEvens(List.of(1, 3, 5)).isEmpty());
        }

        @Test
        @DisplayName("all-even list is preserved (true branch only)")
        void allEvenPreserved() {
            assertEquals(List.of(2, 4, 6), App.filterEvens(List.of(2, 4, 6)));
        }

        @Test
        @DisplayName("negative even numbers and zero are treated as even")
        void negativeEvensAndZeroAreEven() {
            // -4 % 2 == 0 and 0 % 2 == 0 in Java, so both are kept
            assertEquals(List.of(-4, 0), App.filterEvens(List.of(-4, -3, 0, 1)));
        }

        @Test
        @DisplayName("null list throws NullPointerException (A1)")
        void nullThrows() {
            assertThrows(NullPointerException.class, () -> App.filterEvens(null));
        }
    }

    // ---------------------------------------------------------------------
    // mostCommonWord(String)
    // ---------------------------------------------------------------------
    @Nested
    @DisplayName("mostCommonWord(String)")
    class MostCommonWordTests {

        @Test
        @DisplayName("returns the word with the highest frequency")
        void returnsMostFrequentWord() {
            String text = "the cat sat on the mat the cat ran";
            // "the" appears 3 times, more than any other word
            assertEquals("the", App.mostCommonWord(text));
        }

        @Test
        @DisplayName("is case-insensitive and splits on punctuation")
        void caseInsensitiveAndPunctuationSplit() {
            String text = "Apple, apple; APPLE! banana.";
            // All three "apple" variants normalise to "apple"
            assertEquals("apple", App.mostCommonWord(text));
        }

        @Test
        @DisplayName("single word text returns that word (boundary)")
        void singleWord() {
            assertEquals("hello", App.mostCommonWord("hello"));
        }

        @Test
        @DisplayName("empty string returns empty string due to split quirk (A2, boundary)")
        void emptyStringReturnsEmpty() {
            // "".split("\\W+") yields a single "" token, which becomes the max key
            assertEquals("", App.mostCommonWord(""));
        }

        @Test
        @DisplayName("null input throws NullPointerException (A1)")
        void nullThrows() {
            assertThrows(NullPointerException.class, () -> App.mostCommonWord(null));
        }
    }
}
