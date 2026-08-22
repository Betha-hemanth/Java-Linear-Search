package project;

import java.util.*;

public class linearsearch {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] nums = { 1, 5, 75, 85, 35, 45, 52 };
		int target = 855;
		int ans = search(nums, target);
		System.out.println(ans);
	}

	static int search(int[] arr, int target) {

		if (arr.length == 0) {
			return -1;
		}

		for (int i = 0; i < arr.length; i++) {

			int element = arr[i];
			if (element == target) {

				return i;
			}

		}
		return -1;
	}

}
