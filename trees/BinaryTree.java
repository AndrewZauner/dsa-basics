package trees;
import linkedlists.Position;

public interface BinaryTree<E> extends Tree<E> {
	public Position<E> left(Position<E> v) throws IllegalArgumentException;
	public Position<E> right(Position<E> v)	throws IllegalArgumentException;
	Position<E> sibling(Position<E> p) throws IllegalArgumentException;
}

