package sortingsearching;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class BinarySearch {

	/** 
	 * Returns true if the target value is found in the indicated portion of the data array.
	 * This search only considers the array portion from data[low] to data[high] inclusive.
	 */
	public static int binarySearch(int[] data, int target, int low, int high) {
		if (low > high)
			return -1;                                           // interval empty; no match
		else {
			int mid = (low + high) / 2;
			if (target == data[mid])
				return mid;                                          // found a match
			else if (target < data[mid])
				return binarySearch(data, target, low, mid - 1);      // recur left of the middle
			else
				return binarySearch(data, target, mid + 1, high);     // recur right of the middle
		}
	}

	public static boolean linearSearch(int[] data, int target, int low, int high) {
		for (int i=low; i<=high; ++i) {
			if (target == data[i]) 
				return true;
		}
		return false;
	}
	
//	// Demonstration of a public wrapper function with cleaner signature
//	/** Returns true if the target value is found in the data array. */
//	public static boolean binarySearch(int[] data, int target) {
//		return binarySearch(data, target, 0, data.length - 1);   // use parameterized version
//	}
//
//
//	/** Returns true if the target value is found in the data array. */
//	public static boolean binarySearchIterative(int[] data, int target) {
//		int low = 0;
//		int high = data.length - 1;
//		while (low <= high) {
//			int mid = (low + high) / 2;
//			if (target == data[mid])          // found a match
//				return true;
//			else if (target < data[mid])
//				high = mid - 1;                 // only consider values left of mid
//			else
//				low = mid + 1;                  // only consider values right of mid
//		}
//		return false;                       // loop ended without success
//	}

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Input the size: ");
		int n = input.nextInt();
		input.close();

		// Generate random elements in an array
		int rng = n / 10;
		int[] A = new int[n];
		Random rand = new Random();
		for (int i=0; i<n; i++) {
			A[i] = rand.nextInt(rng);
		}

//		int target = rand.nextInt(rng);
		int target = 10;
		
		// Sort the sequence
		int[] B = Arrays.copyOf(A, n);       // make copy of data
		Arrays.sort(B);   
				
		// Test linear search
		long startTime = System.currentTimeMillis();
		boolean found = linearSearch(B, target, 0, B.length-1);
		long endTime = System.currentTimeMillis();
		System.out.println("linear search : " + found + ", " + (endTime - startTime) + " ms.");
		
		// Test binary search
		startTime = System.currentTimeMillis();
		int found1 = binarySearch(B, target, 0, B.length-1);
		endTime = System.currentTimeMillis();
		System.out.println("binary search : " + found1 + ", " + (endTime - startTime) + " ms.");
	}
}
