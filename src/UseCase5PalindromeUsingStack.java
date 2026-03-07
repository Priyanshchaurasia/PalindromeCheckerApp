import java.util.Stack;

/**
 * =====================================================
 * USE CASE 5 - Palindrome Check Using Stack
 * =====================================================
 *
 * Goal:
 * Use stack to reverse characters and validate palindrome.
 */

public class UseCase5PalindromeUsingStack {

    public static void main(String[] args) {

        String word = "MADADAM";

        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        String reversed = "";

        // Pop characters from stack
        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }

        // Compare original and reversed string
        if (word.equals(reversed)) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }

    }
}