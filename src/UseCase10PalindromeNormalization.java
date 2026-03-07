
public class UseCase10PalindromeNormalization {

    public static void main(String[] args) {

        String text = "A man a plan a canal Panama";

        // Normalize string (remove spaces and convert to lowercase)
        String normalized = text.replaceAll("\\s+", "").toLowerCase();

        boolean isPalindrome = true;

        int left = 0;
        int right = normalized.length() - 1;

        // Compare characters
        while (left < right) {

            if (normalized.charAt(left) != normalized.charAt(right)) {

                isPalindrome = false;
                break;

            }

            left++;
            right--;

        }

        // Print result
        if (isPalindrome) {

            System.out.println("The sentence \"" + text + "\" is a Palindrome.");

        } else {

            System.out.println("The sentence \"" + text + "\" is NOT a Palindrome.");

        }

    }
}