package project;

public class searchingminimumno {
	public static void main(String[] args) {
		int[] arr = { 99, 25, 58, 52, 69, 45, 3 };
		System.out.println(min(arr));

	}

	static int min(int[] arr) {
		int ans = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < ans) {
				ans = arr[i];
			}

		}
		return ans;
	}

}
