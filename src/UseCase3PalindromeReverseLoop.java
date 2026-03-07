/**
 * =====================================================
 * USE CASE 3 - Palindrome Check Using String Reversal
 * =====================================================
 *
 * Goal:
 * Check whether a string is a palindrome by reversing it.
 */

public class UseCase3PalindromeReverseLoop {

    public static void main(String[] args) {

        // Original string
        String word = "racecar";

        // Variable to store reversed string
        String reversed = "";

        // Reverse the string using loop
        for (int i = word.length() - 1; i >= 0; i--) {

            reversed = reversed + word.charAt(i);

        }

        // Compare original and reversed strings
        if (word.equals(reversed)) {

            System.out.println("The word \"" + word + "\" is a Palindrome.");

        } else {

            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");

        }

    }
}