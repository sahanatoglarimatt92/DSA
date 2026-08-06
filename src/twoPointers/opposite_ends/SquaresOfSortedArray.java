package twoPointers.opposite_ends;

import java.util.Arrays;

/**
 * Returns the squares of a sorted integer array
 * in non-decreasing order using opposite-end two pointers.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class SquaresOfSortedArray {
	/**
	 * Squares each number and returns the results
	 * in non-decreasing order.
	 *
	 * @param nums integer array sorted in non-decreasing order
	 * @return sorted array containing the square of each number
	 * @throws IllegalArgumentException if the input array is null
	 */
	public int[] sortedSquares(int[] nums) {

		if (nums == null) {
			throw new IllegalArgumentException("Input array must not be null.");
		}

		int left = 0;
		int right = nums.length - 1;
		int resultIndex = nums.length - 1;
		int[] result = new int[nums.length];

		while (left <= right) {
			int leftSquare = nums[left] * nums[left];
			int rightSquare = nums[right] * nums[right];

			if (leftSquare > rightSquare) {
				result[resultIndex] = leftSquare;
				left++;
			} else {
				result[resultIndex] = rightSquare;
				right--;
			}

			resultIndex--;
		}

		return result;
	}

	public static void main(String[] args) {
		SquaresOfSortedArray obj = new SquaresOfSortedArray();
		int[] arr1 = {-4, -1, 0, 3, 10};
		int[] arr2 = {-4};
		int[] arr3 = {-4, -4};
		int[] arr4 = {};
		int[] arr5 = {-7, -3, -1};
		int[] arr6 = {1, 2, 3, 4};

		System.out.println(Arrays.toString(obj.sortedSquares(arr1)));
		System.out.println(Arrays.toString(obj.sortedSquares(arr2)));
		System.out.println(Arrays.toString(obj.sortedSquares(arr3)));
		System.out.println(Arrays.toString(obj.sortedSquares(arr4)));
		System.out.println(Arrays.toString(obj.sortedSquares(arr5)));
		System.out.println(Arrays.toString(obj.sortedSquares(arr6)));
	} 
}
