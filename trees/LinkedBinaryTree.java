package trees;
import linkedlists.Position;

public class LinkedBinaryTree<E> extends AbstractBinaryTree<E> {
	
	//---------------- nested Node class ----------------
	protected static class Node<E> implements Position<E> {
		private E element;		// an element stored at this node
		private Node<E> parent;		// a reference to the parent node (if any)
		private Node<E> left;		// a reference to the left child (if any)
		private Node<E> right;		// a reference to the right child (if any)
		// Constructs a node with the given element and neighbors. 
		public Node(E e, Node<E> above, Node<E> leftChild, Node<E> rightChild) {
			element = e;
			parent = above;
			left = leftChild;
			right = rightChild;
		}
		
		// Accessory methods
		public E getElement( ) { return element; }
		public Node<E> getParent( ) { return parent; }
		public Node<E> getLeft( ) { return left; }
		public Node<E> getRight( ) { return right; }
		
		// update methods
		public void setElement(E e) { element = e; }
		public void setParent(Node<E> parentNode) { parent = parentNode; }
		public void setLeft(Node<E> leftChild) { left = leftChild; }
		public void setRight(Node<E> rightChild) { right = rightChild; }
	} //----------- end of nested Node class -----------
	
	// LinkedBinaryTree instance variables
	protected Node<E> root = null;	// root of the tree
	private int size = 0;	// number of nodes in the tree
	
	// constructor
	public LinkedBinaryTree( ) { }	// constructs an empty binary tree

	// accessor methods (not already implemented in AbstractBinaryTree)
	public int size( ) { return size; }
	public Position<E> root( ) { return root; }
	public Position<E> parent(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		return node.getParent( );
	}
	public Position<E> left(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		return node.getLeft( );
	}
	public Position<E> right(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		return node.getRight( );
	}

	// update methods supported by this class
	// Places element e at the root of an empty tree and returns its new Position. 
	public Position<E> addRoot(E e) throws IllegalStateException {
		if (!isEmpty( )) throw new IllegalStateException("Tree is not empty");
		root = createNode(e, null, null, null);
		size = 1;
		return root;
	}
	// Creates a new left child of Position p storing element e; returns its Position. 
	public Position<E> addLeft(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> parent = validate(p);
		if (parent.getLeft( ) != null)
			throw new IllegalArgumentException("p already has a left child");
		Node<E> child = createNode(e, parent, null, null);
		parent.setLeft(child);
		size++;
		return child;
	}
	// Creates a new right child of Position p storing element e; returns its Position. 
	public Position<E> addRight(Position<E> p, E e)	throws IllegalArgumentException {
		Node<E> parent = validate(p);
		if (parent.getRight( ) != null)
			throw new IllegalArgumentException("p already has a right child");
		Node<E> child = createNode(e, parent, null, null);
		parent.setRight(child);
		size++;
		return child;
	}
	// Replaces the element at Position p with e and returns the replaced element.
	public E set(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> node = validate(p);
		E temp = node.getElement( );
		node.setElement(e);
		return temp;
	}

    // Attaches trees t1 and t2 as left and right subtrees of external p. 
	public void attach(Position<E> p, LinkedBinaryTree<E> t1,
			LinkedBinaryTree<E> t2) throws IllegalArgumentException {
		Node<E> node = validate(p);
		if (isInternal(p)) throw new IllegalArgumentException("p must be a leaf");
		size += t1.size( ) + t2.size( );
		if (!t1.isEmpty( )) {
			// attach t1 as left subtree of node
			t1.root.setParent(node);
			node.setLeft(t1.root);
			t1.root = null;
			t1.size = 0;
		}
		if (!t2.isEmpty( )) {
			// attach t2 as right subtree of node
			t2.root.setParent(node);
			node.setRight(t2.root);
			t2.root = null;
			t2.size = 0;
		}
	}
	// Removes the node at Position p and replaces it with its child, if any. 
	public E remove(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		if (numChildren(p) == 2)
			throw new IllegalArgumentException("p has two children");
		Node<E> child = (node.getLeft( ) != null ? node.getLeft( ) : node.getRight( ) );
		if (child != null)
			child.setParent(node.getParent( )); // child�s grandparent becomes its parent
		if (node == root)
			root = child;
		// child becomes root
		else {
			Node<E> parent = node.getParent( );
			if (node == parent.getLeft( ))
				parent.setLeft(child);
			else
				parent.setRight(child);
		}
		size--;
		E temp = node.getElement( );
		node.setElement(null);
		// help garbage collection
		node.setLeft(null);
		node.setRight(null);
		node.setParent(node);
		// our convention for defunct node
		return temp;
	}

	// Nonpublic utility
	// Factory function to create a new node storing element e.
	protected Node<E> createNode(E e, Node<E> parent, Node<E> left, Node<E> right) {
		return new Node<E>(e, parent, left, right);
	}
	// Validates the position and returns it as a node. 
	protected Node<E> validate(Position<E> p) throws IllegalArgumentException {
		if (!(p instanceof Node))
			throw new IllegalArgumentException("Not valid position type");
		Node<E> node = (Node<E>) p;  		// safe cast
		if (node.getParent( ) == node)			// our convention for defunct node
			throw new IllegalArgumentException("p is no longer in the tree");
		return node;
	}
	
	public void printElement(Position<E> p) {
		System.out.println(p.getElement());
		for(Position<E> c : children(p))
			if(numChildren(c) == 0)
			System.out.println(c.getElement());
			else 
				printElement(c);
			
		
	}
	
	public void printDepth(Position<E> p, int d) {
		System.out.println(p.getElement().toString() + " -- " + Integer.toString(d));
		for(Position<E> c : children(p)) {
			printDepth(c, d + 1);
		}
	}
				


	public static void main(String[] args) {
		LinkedBinaryTree<Integer> T = new LinkedBinaryTree<>();
		Position<Integer> n0 = T.addRoot(7);
		Position<Integer> n1 = T.addLeft(n0, 6);
		Position<Integer> n2 = T.addRight(n0, 1);
		Position<Integer> n3 = T.addLeft(n1, 5);
		Position<Integer> n4 = T.addRight(n1, 4);
		Position<Integer> n5 = T.addLeft(n4, 3);
		Position<Integer> n6 = T.addRight(n4, 2);
		
//		System.out.println("For the root:");
//		T.printElement(n0);
//		
//		System.out.println("For left of the root:");
//		T.printElement(n1);
		
		T.printDepth(n0, 0);
	}
	}

	
