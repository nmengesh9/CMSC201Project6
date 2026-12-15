/*
 * Class: CMSC201
 * Instructor: Professor Grinberg
 * Description: Listing 6.7 PrimeNumberMethod. Provides the isPrime method
 *              that is tested by PrimeNumberMethodTest.
 * Date: 12/14/26
 * Platform/compiler: OpenJDK 21 (javac), JUnit 4.13.2
 * I pledge that I have completed the programming assignment independently.
   I have not copied the code from a student or any source.
   I have not given my code to any student.
   Print your Name here: Noah Mengesha
*/

/**
 * Contains a method that decides whether an integer is a prime number.
 * This is the class from Listing 6.7 that the JUnit test class exercises.
 */
public class PrimeNumberMethod {

    /**
     * Checks whether a number is prime by trying every divisor from 2
     * up to number / 2.
     *
     * @param number the integer to check
     * @return true if no divisor was found, otherwise false
     */
    public static boolean isPrime(int number) {
        for (int divisor = 2; divisor <= number / 2; divisor++) {
            if (number % divisor == 0) { // number is not prime
                return false;
            }
        }
        return true; // number is prime
    }
}
