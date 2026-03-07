/**
 * ====================================================
 * USE CASE 2 - Hardcoded Palindrome Check
 * ====================================================
 *
 * Goal:
 * Display whether a hardcoded string is a palindrome.
 *
 * @version 1.0
 */

public class UseCase2HardcodedPalindromeCheck {

    public static void main(String[] args) {

        // Hardcoded string
        String word = "madam";

        // Reverse the string
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Check palindrome condition
        if (word.equals(reversed)) {
            System.out.println("The word \"" + word + "\" is a palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a palindrome.");
        }

    }
}