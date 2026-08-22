package project;

public class searchingmaxno {
	public static void main(String[] args) {
		int[] arr = { 1, 25, 58, 52, 6, 45, 333 };
		System.out.println(max(arr));

	}

	static int max(int[] arr) {
		int ans = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > ans) {
				ans = arr[i];
			}

		}
		return ans;
	}

}
