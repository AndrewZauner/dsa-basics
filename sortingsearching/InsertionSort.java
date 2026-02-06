package sortingsearching;
import linkedlists.*;

public class InsertionSort {

	public static void insertionSort(int[ ] data) {
		int n = data.length;		
		for (int k = 1; k < n; k++) {  // begin with second element
			int pivot = data[k];				
			int j = k; 			       // find correct index j for pivot
			while (j > 0 && data[j-1] > pivot) { 
				data[j] = data[j-1];   // slide data[j-1] rightward
				j--;         		
			}
			data[j] = pivot;	
		}
	}
	
	public static void printList(int[ ] data) {
		int n = data.length;		
		for (int k = 0; k < n; k++) { 
			System.out.print(data[k] + " ");
		}
		System.out.println();
	}
	
	/** Insertion-sort of a positional list of integers into nondecreasing order */
	public static void insertionSort(PositionalList<Integer> list) {
		Position<Integer> marker = list.first();         // last position known to be sorted
		while (marker != list.last()) {
			Position<Integer> pivot = list.after(marker);
			int value = pivot.getElement();                
			
			if (value > marker.getElement())               // pivot is already sorted
				marker = pivot;
			else {                                         // must relocate pivot
				Position<Integer> walk = marker;           
				while (walk != list.first() && list.before(walk).getElement() > value)
					walk = list.before(walk);
				list.remove(pivot);                        // remove pivot entry and
				list.addBefore(walk, value);               // reinsert value in front of walk
			}
		}
	}

	public static void printList(PositionalList<Integer> list) {
		if (list.isEmpty()) return;
		
		Position<Integer> marker = list.first();
		while (marker != list.last()) {
			System.out.print(marker.getElement() + " ");
			marker = list.after(marker);
		}
		System.out.println(marker.getElement());
	}
	
	public static void main(String[] args) {
		int[][] tests = {
				{},
				{1},
				{1, 2},
				{2, 1},
				{3, 5, 2, 4, 1, 9, 10, 12, 11, 8, 7, 6},
		};

		// Array-based insertion-sort
//		for (int[] raw : tests) {
//			System.out.println("Before:");
//			printList(raw);
//			
//			insertionSort(raw);
//			System.out.println("After:");
//			printList(raw);
//			System.out.println();
//		}
		
		// List-based insertion-sort
		for (int[] raw : tests) {
			PositionalList<Integer> data = new LinkedPositionalList<Integer>();
			for (int c : raw) {
				data.addLast(c);
			}
			
			System.out.println("Before:");
			printList(data);
			
			insertionSort(data);
			System.out.println("After:");
			printList(data);
			System.out.println();
		}
	}
}
