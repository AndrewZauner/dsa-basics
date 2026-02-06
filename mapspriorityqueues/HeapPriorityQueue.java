package mapspriorityqueues;
import java.util.Comparator;
import java.util.ArrayList;

public class HeapPriorityQueue<K,V> extends AbstractPriorityQueue<K,V> {
	protected ArrayList<Entry<K,V>> heap = new ArrayList<>( );
	
	// constructors
	public HeapPriorityQueue( ) { super( ); }
	public HeapPriorityQueue(Comparator<K> comp) { super(comp); }
	public HeapPriorityQueue(K[] keys, V[] values) {
		super( ); 
		for (int i=0; i<keys.length; ++i) {
			Entry<K,V> e = new PQEntry<>(keys[i], values[i]);
			heap.add(e);
		}
	}

	// protected utilities
	protected int parent(int j) { return (j-1) / 2; }	// truncating division
	protected int left(int j) { return 2*j + 1; }
	protected int right(int j) { return 2*j + 2; }
	protected boolean hasLeft(int j) { return left(j) < heap.size( ); }
	protected boolean hasRight(int j) { return right(j) < heap.size( ); }
	protected void swap(int i, int j) {
		Entry<K,V> temp = heap.get(i);
		heap.set(i, heap.get(j));
		heap.set(j, temp);
	}
	protected void upheap(int j) {
		while (j > 0) {			// continue until reaching root (or break statement)
			int p = parent(j);
			if (compare(heap.get(j), heap.get(p)) >= 0) break; // heap property verified
			swap(j, p);
			j = p;			// continue from the parent's location
		}
	}
	protected void downheap(int j) {
		while (hasLeft(j)) {	     // continue to bottom (or break statement)
			int leftIndex = left(j);
			int c = leftIndex;	 
			if (hasRight(j)) {
				int rightIndex = right(j);
				if (compare(heap.get(leftIndex), heap.get(rightIndex)) > 0)
					c = rightIndex;	 // right child is smaller
			}

			if (compare(heap.get(c), heap.get(j)) >= 0)	break;	// heap property verified
			swap(j, c);
			j = c;	                 // continue at position of the child
		}
	}

	// public methods in interface
	public int size( ) { return heap.size( ); }
	public Entry<K,V> min( ) {
		if (heap.isEmpty( )) return null;
		return heap.get(0);
	}
	public Entry<K,V> insert(K key, V value) throws IllegalArgumentException {
		checkKey(key);		        // auxiliary key-checking method (could throw exception)
		Entry<K,V> newest = new PQEntry<>(key, value);
		heap.add(newest);		    // add to the end of the list
		upheap(heap.size( ) - 1);	// upheap newly added entry
		return newest;
	}
	public Entry<K,V> removeMin( ) {
		if (heap.isEmpty( )) return null;
		Entry<K,V> answer = heap.get(0);
		swap(0, heap.size( ) - 1);		// put minimum item at the end
		heap.remove(heap.size( ) - 1);	// and remove it from the list;
		downheap(0);		            // then fix new root
		return answer;
	}
	public static void main(String[] args) {
		HeapPriorityQueue<Integer, String> A = new HeapPriorityQueue<Integer, String>();
		
		A.insert(105, "Rob");
		A.insert(300, "Mike");
		A.insert(20, "Rose");
		A.insert(113, "Jill");
		A.insert(99, "Jack");
		
		int iter = A.size();
		
		for (int i=0; i< iter; i++) {
			System.out.println(A.removeMin().getValue());

		}
	}
}


