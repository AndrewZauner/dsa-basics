package mapspriorityqueues;
import java.util.Arrays;
import java.util.Random;
import linkedlists.*;

public class PQSort {

	// Sorts sequence S, using initially empty priority queue P to produce the order. 
	public static <E> void pqSort(PositionalList<E> S, PriorityQueue<E,?> P) {
		int n = S.size();
		for (int j=0; j < n; j++) {
			E element = S.remove(S.first());
			P.insert(element, null);             // element is key; null value
		}
		for (int j=0; j < n; j++) {
			E element = P.removeMin().getKey();
			S.addLast(element);                  // the smallest key in P is next placed in S
		}
	}
	
	// Print the first n elements in S
	public static <E> void printKeys(PositionalList<E> S, int n) {
		Position<E> walk = S.first();		
		for (int j=0; walk!=null && j<n; j++) {
			E ele = walk.getElement();
			System.out.print(ele + " "); 
			walk = S.after(walk);
		}
		System.out.println();
	}
	
	//===================================================================
	// Main function
	public static void main(String[] args) {
		
		// Generate random elements in two arrays
		int n = 100000;
		Integer[] keys = new Integer[n];
		int rng = n * 10;
		Random rand = new Random();
		for (int i=0; i<n; i++) {
			keys[i] = rand.nextInt(rng);
		}

		// Build the lists
		PositionalList<Integer> s0 = new LinkedPositionalList<>(keys);
		PositionalList<Integer> s1 = new LinkedPositionalList<>(keys);
		PositionalList<Integer> s2 = new LinkedPositionalList<>(keys);
		
		// Build the empty priority queues
		UnsortedPriorityQueue<Integer,Integer> q0 = new UnsortedPriorityQueue<>();
		SortedPriorityQueue<Integer,Integer> q1 = new SortedPriorityQueue<>();
		HeapPriorityQueue<Integer,Integer> q2 = new HeapPriorityQueue<>();
				
		// Test unsorted list sorting
		int printlength = 10;
		printKeys(s0, printlength);
		long startTime = System.currentTimeMillis();
		pqSort(s0, q0);
		long endTime = System.currentTimeMillis();
		printKeys(s0, printlength);
		System.out.println("Unsorted Queue Sort : " + (endTime - startTime) + " ms.\n");
				
		// Test sorted list sorting
		printKeys(s1, printlength);
		startTime = System.currentTimeMillis();
		pqSort(s1, q1);
		endTime = System.currentTimeMillis();
		printKeys(s1, printlength);
		System.out.println("Sorted Queue Sort : " + (endTime - startTime) + " ms.\n");
	
		// Test heap sorting
		printKeys(s2, printlength);
		startTime = System.currentTimeMillis();
		pqSort(s2, q2);
		endTime = System.currentTimeMillis();
		printKeys(s2, printlength);
		System.out.println("Heap Queue Sort : " + (endTime - startTime) + " ms.\n");
	
		// Test build-in sorting
		Integer[] A = Arrays.copyOf(keys, n);      
		startTime = System.currentTimeMillis();
		Arrays.sort(A);  
		endTime = System.currentTimeMillis();
		System.out.println("Java Arrays Sort : " + (endTime - startTime) + " ms.\n");
	}
}
