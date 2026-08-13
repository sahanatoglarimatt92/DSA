package twoPointers.opposite_ends;

import java.util.Arrays;

/**
 * Determines the minimum number of boats required
 * to rescue all people using a greedy two-pointer approach.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */
public class BoatsToSavePeople {

	/**
	 * Returns the minimum number of boats required.
	 *
	 * @param people array of people's weights
	 * @param limit maximum weight each boat can carry
	 * @return minimum number of boats
	 * @throws IllegalArgumentException if input is invalid
	 */
	public int numRescueBoats(int[] people, int limit) {
		if (people == null || people.length == 0) {
			throw new IllegalArgumentException(
					"People array must not be null or empty.");
		}

		Arrays.sort(people);

		int left = 0;
		int right = people.length - 1;
		int boatCount = 0;

		while (left <= right) {
			int leftPerson = people[left];
			int rightPerson = people[right];

			if ((leftPerson + rightPerson) <= limit) {
				left++;
			} 

			right--;
			boatCount++;
		}

		return boatCount;
	}

	public static void main(String[] args) {
		BoatsToSavePeople obj = new BoatsToSavePeople();

		int[] people1 = {1,2};
		int limit1 = 5;
		System.out.println(obj.numRescueBoats(people1, limit1));

		int[] people2 = {3,2,2,1};
		int limit2 = 3;
		System.out.println(obj.numRescueBoats(people2, limit2));

		int[] people3 = {3,5,3,4};
		int limit3 = 5;
		System.out.println(obj.numRescueBoats(people3, limit3));		
	}

}
