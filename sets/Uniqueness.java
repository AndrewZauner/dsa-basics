package sets;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

class Uniqueness {

	public static int unique1(int[] data) {
		int count = 0;
		int n = data.length;
		for (int j=0; j < n-1; j++)
			for (int k=j+1; k < n; k++)
				if (data[j] == data[k])
					count++;                       // found a matching pair	
		return count;
	}

	public static int unique2(int[] data) {
		int count = 0;
		int n = data.length;
		int[] temp = Arrays.copyOf(data, n);       // make copy of data
		Arrays.sort(temp);   
		for (int j=0; j < n-1; j++)
			if (temp[j] == temp[j+1])              // check neighboring entries
				count++;                           // found a matching pair	
		return count;		
	}

	public static void printArray(int[] data) {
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
		int[] A = new int[n];
		Random rand = new Random();
		for (int i=0; i<n; i++) {
			A[i] = rand.nextInt(n*100);
		}
		
		// Test unique1
		long startTime = System.currentTimeMillis();
		int count = unique1(A);
		long endTime = System.currentTimeMillis();
		System.out.println("unique 1: " + count + " matchings, " + (endTime - startTime) + " ms.");
		
		// Test unique2
		startTime = System.currentTimeMillis();
		count = unique2(A);
		endTime = System.currentTimeMillis();
		System.out.println("unique 2: " + count + " matchings, " + (endTime - startTime) + " ms.");
	}
}
