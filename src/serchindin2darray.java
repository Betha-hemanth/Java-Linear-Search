package project;

import java.util.*;

public class serchindin2darray {
	public static void main(String[] args) {
		int[][] arr = { { 1, 4, 5 }, { 45, 56, 78, 39 }, { 47, 38 }, { 49, 99, 108 } };
		int target = 4;
		int[] ans = search(arr, target);
		System.out.println(Arrays.toString(ans));
	}

	static int[] search(int[][] arr, int target) {
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr[row].length; col++) {
				int element = arr[row][col];
				if (element == target) {
					return new int[] { row, col };
				}
			}
		}
		return new int[] { -1, -1 };
	}

}
