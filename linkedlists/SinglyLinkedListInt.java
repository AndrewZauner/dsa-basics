package linkedlists;

public class SinglyLinkedListInt {
	
	//---------------- nested Node class ----------------
	private static class Node {
		private int element;		// reference to the element stored at this node
		private Node next;		// reference to the subsequent node in the list
		public Node(int e, Node n) {
			element = e;
			next = n;
		}
		public int getElement( ) { return element; }
		public Node getNext( ) { return next; }
		public void setNext(Node n) { next = n; }
	} 
	//----------- end of nested Node class -----------
	
	// instance variables of the SinglyLinkedList
	private Node head = null;	// head node of the list (or null if empty)
	private Node tail = null;	// last node of the list (or null if empty)
	private int size = 0;	// number of nodes in the list
	
	public SinglyLinkedListInt( ) { }	// constructs an initially empty list
	
	// access methods
	public int size( ) { return size; }
	public boolean isEmpty( ) { return size == 0; }
	public int first( ) {		// returns (but does not remove) the first element
		if (isEmpty( )) return -1;
		return head.getElement( );
	}
	public int last( ) {		// returns (but does not remove) the last element
		if (isEmpty( )) return -1;
		return tail.getElement( );
	}
	public void printList() {		// output all nodes
		Node nextnode = head;
		while (nextnode != null)
		{
			System.out.print(nextnode.element + " ");
			nextnode = nextnode.next;
		}
		System.out.println();
	}
	
	// update methods
	public void addFirst(int e) { 		// adds element e to the front of the list
		head = new Node(e, head);		// create and link a new node
		if (size == 0)
			tail = head;		        // special case: new node becomes tail also
		size++;
	}
	public void addLast(int e) {  		// adds element e to the end of the list
		Node newest = new Node(e, null); // node will eventually be the tail
		if (isEmpty( ))
			head = newest;		        // special case: previously empty list
		else
			tail.setNext(newest);		// new node after existing tail
		tail = newest;		            // new node becomes the tail
		size++;
	}
	public int removeFirst( ) {		    // removes and returns the first element
		if (isEmpty( )) return -1;	    // nothing to remove
		int answer = head.getElement( );
		head = head.getNext( ); 		// will become null if list had only one node
		size--;
		if (size == 0)
			tail = null;		        // special case as list is now empty
		return answer;
	}
	
	// The main method
	public static void main(String[] args) {	
		int[] scores = {750, 1105, 590, 740, 510, 660, 720, 400};
		SinglyLinkedListInt lst = new SinglyLinkedListInt();
		
		for (int i=0; i<scores.length; ++i)
		{
			lst.addLast(scores[i]);
			lst.printList();
		}
		lst.printList();
	}
}

