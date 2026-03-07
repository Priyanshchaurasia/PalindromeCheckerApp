public class UseCase9PalindromeRecursion {

    public static void main(String[] args) {

        String word = "madam";

        if (isPalindrome(word, 0, word.length() - 1)) {

            System.out.println("The word \"" + word + "\" is a Palindrome.");

        } else {

            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");

        }

    }

    // Recursive method
    public static boolean isPalindrome(String str, int start, int end) {

        // Base condition
        if (start >= end) {
            return true;
        }

        // Compare characters
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recursive call
        return isPalindrome(str, start + 1, end - 1);

    }
}