/*
 * Class: CMSC201
 * Instructor: Professor Grinberg
 * Description: JUnit test class for the length, charAt, substring and
 *              indexOf methods of java.lang.String.
 * Date: 12/14/26
 * Platform/compiler: OpenJDK 21 (javac), JUnit 4.13.2
 * I pledge that I have completed the programming assignment independently.
   I have not copied the code from a student or any source.
   I have not given my code to any student.
   Print your Name here: Noah Mengesha
*/

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

/**
 * Tests the length, charAt, substring and indexOf methods of
 * {@link java.lang.String}. Each method has a test for normal use,
 * a test for edge cases, and a test for bad input where the Java API says
 * an exception is thrown.
 */
public class StringTest {

    /** A sample string used by most of the tests. */
    private final String text = "Hello, World";

    // ---------------------------------------------------------------- length

    /** length() returns the number of characters in a normal string. */
    @Test
    public void testLength() {
        assertEquals(12, text.length());
        assertEquals(1, "a".length());
    }

    /** length() of an empty string is 0 and spaces are counted. */
    @Test
    public void testLengthEmptyAndSpaces() {
        assertEquals(0, "".length());
        assertEquals(3, "   ".length());
    }

    // ---------------------------------------------------------------- charAt

    /** charAt() returns the first, a middle and the last character. */
    @Test
    public void testCharAt() {
        assertEquals('H', text.charAt(0));
        assertEquals(',', text.charAt(5));
        assertEquals('d', text.charAt(text.length() - 1));
    }

    /** charAt() throws when the index is negative. */
    @Test(expected = StringIndexOutOfBoundsException.class)
    public void testCharAtNegativeIndex() {
        text.charAt(-1);
    }

    /** charAt() throws when the index equals length(). */
    @Test(expected = StringIndexOutOfBoundsException.class)
    public void testCharAtIndexEqualsLength() {
        text.charAt(text.length());
    }

    /** charAt() on an empty string always throws. */
    @Test(expected = StringIndexOutOfBoundsException.class)
    public void testCharAtEmptyString() {
        "".charAt(0);
    }

    // ------------------------------------------------------------- substring

    /** substring(begin) returns everything from begin to the end. */
    @Test
    public void testSubstringOneArgument() {
        assertEquals("World", text.substring(7));
        assertEquals(text, text.substring(0));
        assertEquals("", text.substring(text.length()));
    }

    /** substring(begin, end) includes begin but excludes end. */
    @Test
    public void testSubstringTwoArguments() {
        assertEquals("Hello", text.substring(0, 5));
        assertEquals("World", text.substring(7, 12));
        assertEquals("o, W", text.substring(4, 8));
    }

    /** substring(begin, end) with begin == end gives an empty string. */
    @Test
    public void testSubstringEmptyResult() {
        assertEquals("", text.substring(3, 3));
    }

    /** substring() throws when end is smaller than begin. */
    @Test
    public void testSubstringBeginAfterEnd() {
        try {
            text.substring(5, 2);
            fail("Expected StringIndexOutOfBoundsException");
        } catch (StringIndexOutOfBoundsException expected) {
            // test passes
        }
    }

    /** substring() throws when end is past the end of the string. */
    @Test(expected = StringIndexOutOfBoundsException.class)
    public void testSubstringEndTooLarge() {
        text.substring(0, text.length() + 1);
    }

    /** substring(begin) throws when begin is negative. */
    @Test(expected = StringIndexOutOfBoundsException.class)
    public void testSubstringNegativeBegin() {
        text.substring(-1);
    }

    // --------------------------------------------------------------- indexOf

    /** indexOf(char) finds the first matching character. */
    @Test
    public void testIndexOfChar() {
        assertEquals(4, text.indexOf('o'));   // first 'o', not the second
        assertEquals(0, text.indexOf('H'));
        assertEquals(-1, text.indexOf('z'));
    }

    /** indexOf(String) finds the start of the first matching substring. */
    @Test
    public void testIndexOfString() {
        assertEquals(7, text.indexOf("World"));
        assertEquals(0, text.indexOf("Hello"));
        assertEquals(-1, text.indexOf("world")); // case sensitive
        assertEquals(0, text.indexOf(""));       // empty string matches at 0
    }

    /** indexOf(ch, fromIndex) starts searching at fromIndex. */
    @Test
    public void testIndexOfFromIndex() {
        assertEquals(8, text.indexOf('o', 5));
        assertEquals(-1, text.indexOf('o', 9));
        assertEquals(4, text.indexOf('o', -10)); // negative acts like 0
        assertEquals(-1, text.indexOf('H', 100)); // too large gives -1
    }
}
