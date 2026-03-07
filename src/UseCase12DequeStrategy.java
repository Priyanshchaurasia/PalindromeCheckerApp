import java.util.ArrayDeque;
import java.util.Deque;

public class UseCase12DequeStrategy implements UseCase12PalindromeStrategy {

    @Override
    public boolean checkPalindrome(String word) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {

            char front = deque.removeFirst();
            char rear = deque.removeLast();

            if (front != rear) {
                return false;
            }
        }

        return true;
    }
}