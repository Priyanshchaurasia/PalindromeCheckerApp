

public class UseCase4PalindromeCharArray {

    public static void main(String[] args) {

        String word = "madam";

        // Convert string to character array
        char[] characters = word.toCharArray();

        int left = 0;
        int right = characters.length - 1;

        boolean isPalindrome = true;

        // Two-pointer comparison
        while (left < right) {

            if (characters[left] != characters[right]) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }

    }
}