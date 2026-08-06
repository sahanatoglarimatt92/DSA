package twoPointers.opposite_ends;

/**
 * Finds the maximum amount of water that can be contained
 * between two vertical lines using opposite-end two pointers.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class ContainerWithMostWater {

	/**
	 * Returns the maximum water area formed by two lines.
	 *
	 * @param heights array containing the height of each vertical line
	 * @return maximum amount of water that can be contained
	 * @throws IllegalArgumentException if fewer than two heights are provided
	 */
	public int maxArea(int[] heights) {

		if (heights == null || heights.length < 2) {
			throw new IllegalArgumentException(
					"At least two heights are required.");
		}

		int left = 0;
		int right = heights.length - 1;	
		int maxArea = 0;

		while (left < right) {

			int containerWidth = right - left;
			int containerHeight = Math.min(heights[left], heights[right]); 
			int currentArea = containerWidth * containerHeight;

			maxArea = Math.max(maxArea, currentArea);

			if (heights[left] < heights[right]) {
				left++;
			} else {
				right--;
			}
		}

		return maxArea;
	}

	public static void main(String[] args) {
		ContainerWithMostWater obj = new ContainerWithMostWater();

		int[] heights1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
		int[] heights5 = {1,1,1,1,1,1,1,1,1,1};
		int[] heights6 = {0,0,0,0,0,0,0,0,0};

		System.out.println(obj.maxArea(heights1));
		System.out.println(obj.maxArea(heights5));
		System.out.println(obj.maxArea(heights6));
	}
}
