package arrays;

import java.util.Random;
import java.util.Scanner;

class PrefixAverage {

	/** Returns an array a such that, for all j, a[j] equals the average of x[0], ..., x[j]. */
	public static double[] prefixAverage1(double[] x) {
		int n = x.length;
		double[] a = new double[n];    // filled with zeros by default
		for (int j=0; j < n; j++) {
			double total = 0;            // begin computing x[0] + ... + x[j]
			for (int i=0; i <= j; i++)
				total += x[i];
			a[j] = total / (j+1);        // record the average
		}
		return a;
	}

	/** Returns an array a such that, for all j, a[j] equals the average of x[0], ..., x[j]. */
	public static double[] prefixAverage2(double[] x) {
		int n = x.length;
		double[] a = new double[n];    // filled with zeros by default
		double total = 0;              // compute prefix sum as x[0] + x[1] + ...
		for (int j=0; j < n; j++) {
			total += x[j];               // update prefix sum to include x[j]
			a[j] = total / (j+1);        // compute average based on current sum
		}
		return a;
	}

	public static void printArray(double[] data) {
		int n = data.length;
		for (int j=0; j < n; j++)
			System.out.print(data[j] + " ");
		System.out.println();
	}

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		System.out.print("Input the size: ");
		int n = input.nextInt();
		input.close();

		// Generate random elements in an array
		double[] A = new double[n];
		Random rand = new Random();
		for (int i=0; i<n; i++) {
			A[i] = rand.nextDouble() * 100.0;
		}

		// Test unique1
		long startTime = System.currentTimeMillis();
		double[] a = prefixAverage1(A);
		long endTime = System.currentTimeMillis();
		printArray(A);
		System.out.println("prefixAverage 1: " + (endTime - startTime) + " ms.");
		
		// Test unique2
		startTime = System.currentTimeMillis();
		a = prefixAverage2(A);
		endTime = System.currentTimeMillis();
		printArray(A);
		System.out.println("prefixAverage 2: " + (endTime - startTime) + " ms.");
		System.out.flush();
	}
}
