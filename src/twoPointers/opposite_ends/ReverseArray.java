package twoPointers.opposite_ends;

import java.util.Arrays;

/**
 * Reverses an integer array in-place using the
 * opposite-end two-pointer technique.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class ReverseArray {

	/**
	 * Reverses the given integer array in place.
	 *
	 * @param arr integer array to reverse
	 */
	public void reverseArray(int[] arr) {
		if(arr == null || arr.length < 2) {
			return;
		}

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {

			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;			
		}
	}

	public static void main(String[] args) {

		ReverseArray obj = new ReverseArray();

		int[] arr1 = {1, 2, 3, 4, 5};
		int[] arr2 = {10, 20, 30, 40, 50};
		int[] arr3 = {1};
		int[] arr4 = {};
		int[] arr5 = null;

		obj.reverseArray(arr1);
		obj.reverseArray(arr2);
		obj.reverseArray(arr3);
		obj.reverseArray(arr4);
		obj.reverseArray(arr5);

		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		System.out.println(Arrays.toString(arr3));
		System.out.println(Arrays.toString(arr4));
		System.out.println(Arrays.toString(arr5));
	}

}
