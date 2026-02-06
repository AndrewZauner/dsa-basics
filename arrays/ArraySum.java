package arrays;

import java.util.Random;
import java.util.Scanner;

public class ArraySum {

	/** Returns the sum of the first n integers of the given array. */
	public static int linearSum(int[] data, int n) {
		if (n == 0)
			return 0;
		else
			return linearSum(data, n-1) + data[n-1];
	}

	/** Returns the sum of subarray data[low] through data[high] inclusive. */
	public static int binarySum(int[] data, int low, int high) {
		if (low > high)                 // zero elements in subarray
			return 0;
		else if (low == high)           // one element in subarray
			return data[low];
		else {
			int mid = (low + high) / 2;
			return binarySum(data, low, mid) + binarySum(data, mid+1, high);
		}
	}

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		System.out.print("Input the size: ");
		int n = input.nextInt();
		input.close();

		// Generate random elements in an array
		int[] A = new int[n];
		Random rand = new Random();
		for (int i=0; i<n; i++) {
			A[i] = rand.nextInt(n*10);
		}
		
		// Test unique1
		long startTime = System.currentTimeMillis();
		long sum = linearSum(A, n);
		long endTime = System.currentTimeMillis();
		System.out.println("linear sum : " + sum + ", " + (endTime - startTime) + " ms.");
		
		// Test unique2
		startTime = System.currentTimeMillis();
		sum = binarySum(A, 0, n-1);
		endTime = System.currentTimeMillis();
		System.out.println("binary sum: " + sum + ", " + (endTime - startTime) + " ms.");
	}
}
