package project;

public class searchininrange {
	public static void main(String[] args) {
		int[] nums = { 1, 2, 85, 63, 75, 42, 8, 12, 44 };
		int target = 85;
		int start = 1;
		int end = 4;
		System.out.println(search(nums, target, start, end));
	}

	static int search(int[] arr, int target, int start, int end) {
		if (arr.length == 0) {
			return -1;
		}
		for (int i = start; i <= end; i++) {
			int element = arr[i];
			if (target == element) {
				return i;
			}

		}

		return -1;

	}

}
