public class UseCase12StrategyPatternApp {

    public static void main(String[] args) {

        String word = "madam";

        // Choose strategy
        UseCase12PalindromeStrategy strategy = new UseCase12StackStrategy();

        boolean result = strategy.checkPalindrome(word);

        if (result) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }

    }
}