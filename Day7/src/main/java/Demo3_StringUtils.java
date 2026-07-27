public class Demo3_StringUtils {

    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }

        String cleaned = input.toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}