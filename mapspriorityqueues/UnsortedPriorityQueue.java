package mapspriorityqueues;
import linkedlists.*;
import java.util.Comparator;

public class UnsortedPriorityQueue<K,V> extends AbstractPriorityQueue<K,V> {
	private PositionalList<Entry<K,V>> list = new LinkedPositionalList<>( );
	
	// constructors
	public UnsortedPriorityQueue( ) { super( ); }
	public UnsortedPriorityQueue(Comparator<K> comp) { super(comp); }
	public UnsortedPriorityQueue(K[] keys, V[] values) {
		super( ); 
		for (int i=0; i<keys.length; ++i)
		{
			Entry<K,V> e = new PQEntry<>(keys[i], values[i]);
			list.addLast(e);
		}
	}
	
	// methods in interface
	public int size( ) { return list.size( ); }
	public Entry<K,V> insert(K key, V value) throws IllegalArgumentException {
		checkKey(key);	// auxiliary key-checking method (could throw exception)
		Entry<K,V> newest = new PQEntry<>(key, value);
		list.addLast(newest);
		return newest;
	}
	public Entry<K,V> min( ) {
		if (list.isEmpty( )) return null;
		return findMin( ).getElement( );
	}
	public Entry<K,V> removeMin( ) {
		if (list.isEmpty( )) return null;
		return list.remove(findMin( ));
	}
	
	// auxiliary methods
	private Position<Entry<K,V>> findMin( ) { // only called when nonempty
		Position<Entry<K,V>> small = list.first( );
		for (Position<Entry<K,V>> walk : list.positions( ))
			if (compare(walk.getElement( ), small.getElement( )) < 0)
				small = walk;	// found an even smaller key
		return small;
	}
}

