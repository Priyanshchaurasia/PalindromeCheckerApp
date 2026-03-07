import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class UseCase13PerformanceComparison {

    public static void main(String[] args) {

        String word = "madamimadam";

        // Loop method
        long start1 = System.nanoTime();
        boolean loopResult = checkPalindromeLoop(word);
        long end1 = System.nanoTime();

        // Stack method
        long start2 = System.nanoTime();
        boolean stackResult = checkPalindromeStack(word);
        long end2 = System.nanoTime();

        // Deque method
        long start3 = System.nanoTime();
        boolean dequeResult = checkPalindromeDeque(word);
        long end3 = System.nanoTime();

        // Print results
        System.out.println("Loop Method Result: " + loopResult +
                " | Time: " + (end1 - start1) + " ns");

        System.out.println("Stack Method Result: " + stackResult +
                " | Time: " + (end2 - start2) + " ns");

        System.out.println("Deque Method Result: " + dequeResult +
                " | Time: " + (end3 - start3) + " ns");

    }

    // Loop reversal method
    public static boolean checkPalindromeLoop(String word) {

        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }

        return word.equals(reversed);
    }

    // Stack method
    public static boolean checkPalindromeStack(String word) {

        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray()) {
            stack.push(c);
        }

        String reversed = "";

        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        return word.equals(reversed);
    }

    // Deque method
    public static boolean checkPalindromeDeque(String word) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }
}