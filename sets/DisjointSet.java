package sets;
import java.util.Random;
import java.util.Scanner;

class DisjointSet {

	public static int disjoint1(int[] groupA, int[] groupB, int[] groupC) {
		int count = 0;
		for (int a : groupA)
			for (int b : groupB)
				for (int c : groupC)
					if ((a == b) && (b == c))
						count++;           // we found a common value
		return count;                    
	}

	public static int disjoint2(int[] groupA, int[] groupB, int[] groupC) {
		int count = 0;
		for (int a : groupA)
			for (int b : groupB)
				if (a == b)                 // only check C when we find match from A and B
					for (int c : groupC)
						if (a == c)             // and thus b == c as well
							count++;           // we found a common value
		return count;
	}

	public static void initSet(int[] data) {
		Random rand = new Random();
		for (int i=0; i<data.length; i++) {
			int newNumber;
			boolean hasDuplicate;
			do {
				hasDuplicate = false;
				newNumber = rand.nextInt(data.length*5);
				for (int j=0; j<i; j++) 
					if (newNumber == data[j]) {
						hasDuplicate = true;
						break;
						}
			} while (hasDuplicate == true);

			data[i] = newNumber;
		}
	}
	
	public static void printArray(int[] data) {
		int n = data.length;
		for (int j=0; j < n; j++)
			System.out.print(data[j] + " ");
		System.out.println();
	}

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		System.out.print("Input the size of one set: ");
		int n = input.nextInt();
		input.close();

		// Generate random elements in a set
		int[] A = new int[n];
        initSet(A);
		int[] B = new int[n];
        initSet(B);
		int[] C = new int[n];
        initSet(C);

		// Test disjoint1
		long startTime = System.currentTimeMillis();
		int count = disjoint1(A, B, C);
		long endTime = System.currentTimeMillis();
		System.out.println("disjoint1: " + count + " triples, " + (endTime - startTime) + " ms.");

		// Test disjoint2
		startTime = System.currentTimeMillis();
		count = disjoint2(A, B, C);
		endTime = System.currentTimeMillis();
		System.out.println("disjoint2: " + count + " triples, " + (endTime - startTime) + " ms.");
	}
}
