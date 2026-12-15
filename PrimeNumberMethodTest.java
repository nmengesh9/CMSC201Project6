/*
 * Class: CMSC201
 * Instructor: Professor Grinberg
 * Description: JUnit test class for the isPrime method in PrimeNumberMethod
 *              (Listing 6.7).
 * Date: 12/14/26
 * Platform/compiler: OpenJDK 21 (javac), JUnit 4.13.2
 * I pledge that I have completed the programming assignment independently.
   I have not copied the code from a student or any source.
   I have not given my code to any student.
   Print your Name here: Noah Mengesha
*/

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests {@link PrimeNumberMethod#isPrime(int)} with prime numbers,
 * composite numbers, a large prime and the special values 0, 1 and
 * negative numbers.
 */
public class PrimeNumberMethodTest {

    /** The smallest primes are reported as prime. */
    @Test
    public void testSmallPrimes() {
        assertTrue(PrimeNumberMethod.isPrime(2));
        assertTrue(PrimeNumberMethod.isPrime(3));
        assertTrue(PrimeNumberMethod.isPrime(5));
        assertTrue(PrimeNumberMethod.isPrime(7));
        assertTrue(PrimeNumberMethod.isPrime(11));
        assertTrue(PrimeNumberMethod.isPrime(13));
    }

    /** Even numbers greater than 2 are not prime. */
    @Test
    public void testEvenNumbersAreNotPrime() {
        assertFalse(PrimeNumberMethod.isPrime(4));
        assertFalse(PrimeNumberMethod.isPrime(10));
        assertFalse(PrimeNumberMethod.isPrime(100));
    }

    /** Odd composite numbers are not prime, including squares of primes. */
    @Test
    public void testOddCompositeNumbers() {
        assertFalse(PrimeNumberMethod.isPrime(9));
        assertFalse(PrimeNumberMethod.isPrime(15));
        assertFalse(PrimeNumberMethod.isPrime(25));
        assertFalse(PrimeNumberMethod.isPrime(49));
    }

    /** A larger prime and a larger composite number. */
    @Test
    public void testLargerNumbers() {
        assertTrue(PrimeNumberMethod.isPrime(97));
        assertTrue(PrimeNumberMethod.isPrime(7919));
        assertFalse(PrimeNumberMethod.isPrime(7917));
    }

    /** 1 is not a prime number by definition. */
    @Test
    public void testOneIsNotPrime() {
        assertFalse(PrimeNumberMethod.isPrime(1));
    }

    /** 0 is not a prime number. */
    @Test
    public void testZeroIsNotPrime() {
        assertFalse(PrimeNumberMethod.isPrime(0));
    }

    /** Negative numbers are not prime. */
    @Test
    public void testNegativeNumbersAreNotPrime() {
        assertFalse(PrimeNumberMethod.isPrime(-7));
    }
}
