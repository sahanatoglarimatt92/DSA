package twoPointers.opposite_ends;

import java.util.Arrays;

/**
 * Two Sum II - Input Array Is Sorted
 *
 * Problem: Given a 1-indexed array of integers sorted in non-decreasing order,
 * return the 1-based indices of the two numbers such that they add up to the
 * target. Exactly one valid solution exists.
 *
 * Approach: - Use two pointers: - left starts from the beginning. - right
 * starts from the end. - If the sum is smaller than the target, move the left
 * pointer. - If the sum is larger than the target, move the right pointer. - If
 * the sum equals the target, return the 1-based indices.
 *
 * Time Complexity: O(n) Space Complexity: O(1)
 */
public class TwoSum {

	/**
	 * Returns the 1-based indices of two numbers that add up to the target.
	 *
	 * @param nums   sorted integer array
	 * @param target target sum
	 * @return 1-based indices of the two numbers
	 * @throws IllegalArgumentException if the input is invalid or no solution
	 *                                  exists
	 */
	public int[] twoSum(int[] nums, int target) {

		if (nums == null || nums.length < 2) {
			throw new IllegalArgumentException(
					"Array must contain at least two elements.");
		}

		int left = 0;
		int right = nums.length - 1;

		while (left < right) {
			int sum = nums[left] + nums[right];
			if (sum == target) {
				return new int[] { left + 1, right + 1 };
			} else if (sum < target) {
				left++;
			} else {
				right--;
			}
		}

		throw new IllegalArgumentException("No two numbers add up to the target");
	}

	public static void main(String[] args) {
		TwoSum obj = new TwoSum();
		int[] answerArr = obj.twoSum(new int[] { 2, 3, 4, 7, 11, 15 }, 9);
		System.out.println(Arrays.toString(answerArr));

	}
}
