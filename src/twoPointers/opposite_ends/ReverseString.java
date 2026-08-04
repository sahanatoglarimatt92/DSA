package twoPointers.opposite_ends;

import java.util.Arrays;

/**
 * Reverses a character array in place using the opposite-end two-pointer
 * technique.
 *
 * Time Complexity: O(n) Space Complexity: O(1)
 */
public class ReverseString {

	/**
	 * Reverses the given character array in place.
	 *
	 * @param s character array to reverse
	 */
	public void reverseString(char[] s) {

		if (s == null || s.length < 2) {
			return;
		}

		int left = 0;
		int right = s.length - 1;

		while (left < right) {
			char temp = s[left];
			s[left] = s[right];
			s[right] = temp;

			left++;
			right--;
		}
	}

	public static void main(String[] args) {
		ReverseString obj = new ReverseString();
		char[] arr1 = {'h','e','l','l','o'};
		char[] arr2 = {'H','a','n','n','a','h'};
		char[] arr3 = {'a'};
		char[] arr4 = {};

		obj.reverseString(arr1);
		obj.reverseString(arr2);
		obj.reverseString(arr3);
		obj.reverseString(arr4);

		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		System.out.println(Arrays.toString(arr3));
		System.out.println(Arrays.toString(arr4));

	}
}
