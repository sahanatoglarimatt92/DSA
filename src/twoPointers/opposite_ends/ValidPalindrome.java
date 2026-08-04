package twoPointers.opposite_ends;

/**
 * Determines whether a string is a palindrome after ignoring
 * non-alphanumeric characters and character case.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * @param s input string
 * @return true if the string is a valid palindrome; false otherwise
 */
public class ValidPalindrome {

	public boolean isPalindrome(String s) {

		if (s == null) {
			return false;
		}

		int left = 0;
		int right = s.length() - 1;

		while (left < right) {
			while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
				left++;
			}

			while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
				right--;
			}

			if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
				return false;
			}

			left++;
			right--;

		}

		return true;
	}

	public static void main(String[] args) {
		ValidPalindrome obj = new ValidPalindrome();
		System.out.println(obj.isPalindrome("A man, a plan, a canal: Panama"));
		System.out.println(obj.isPalindrome("race a car"));
		System.out.println(obj.isPalindrome(""));
		System.out.println(obj.isPalindrome(" "));
		System.out.println(obj.isPalindrome("0P"));
		System.out.println(obj.isPalindrome(".,"));
		System.out.println(obj.isPalindrome("Madam"));

	}
}
