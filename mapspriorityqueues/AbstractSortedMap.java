package mapspriorityqueues;
import java.util.Comparator;

public abstract class AbstractSortedMap<K,V> extends AbstractMap<K,V> implements SortedMap<K,V> {
	// instance variables
	private Comparator<K> comp;
	
	// constructors
	protected AbstractSortedMap(Comparator<K> c) { comp = c; }
	protected AbstractSortedMap( ) { this(new DefaultComparator<K>( )); }

	// auxiliary methods
	protected int compare(K a, MapEntry<K,V> b) {
		return comp.compare(a, b.getKey( ));
	}
}
