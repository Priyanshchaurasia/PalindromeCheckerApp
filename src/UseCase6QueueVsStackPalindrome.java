import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * =====================================================
 * USE CASE 6 - FIFO vs LIFO Demonstration
 * =====================================================
 *
 * Goal:
 * Demonstrate FIFO vs LIFO using Queue and Stack.
 */

public class UseCase6QueueVsStackPalindrome {

    public static void main(String[] args) {

        String word = "madam";

        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        // Insert characters
        for (int i = 0; i < word.length(); i++) {

            char c = word.charAt(i);

            queue.add(c);   // Enqueue
            stack.push(c);  // Push

        }

        boolean isPalindrome = true;

        // Compare queue dequeue vs stack pop
        while (!queue.isEmpty()) {

            char fromQueue = queue.remove(); // FIFO
            char fromStack = stack.pop();    // LIFO

            if (fromQueue != fromStack) {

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