import java.util.ArrayDeque;
import java.util.Deque;

public class UseCase7DequePalindromeChecker {

    public static void main(String[] args) {

        String word = "madam";

        Deque<Character> deque = new ArrayDeque<>();

        // Insert characters into deque
        for (int i = 0; i < word.length(); i++) {

            deque.addLast(word.charAt(i));

        }

        boolean isPalindrome = true;

        // Compare front and rear
        while (deque.size() > 1) {

            char front = deque.removeFirst();
            char rear = deque.removeLast();

            if (front != rear) {

                isPalindrome = false;
                break;

            }
        }

        // Print result
        if (isPalindrome) {

            System.out.println("The word \"" + word + "\" is a Palindrome.");

        } else {

            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");

        }

    }
}