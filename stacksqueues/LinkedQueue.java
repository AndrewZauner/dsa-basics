package stacksqueues;

public class LinkedQueue<E> implements Queue<E> {
	private SinglyLinkedList<E> list = new SinglyLinkedList<>();
	public LinkedQueue() {}
	public static int lengthOfQueue = 0;
	public int size() {return list.size();}
	public boolean isEmpty() { return list.isEmpty();}
	public void enqueue(E element) { list.addLast(element); }
	public E first() { return list.first(); }
	public E dequeue() { return list.removeFirst(); }
	
	public void concatonate(LinkedQueue<E> Q2) { 
		lengthOfQueue = Q2.size();
		for (int i=0; i<lengthOfQueue; ++i) {
			this.enqueue(Q2.dequeue()); }
	}
	
	public static void main(String[] args) {
	LinkedQueue<String> myq = new LinkedQueue<String>();
	String[] names = {"Rob", "Mike", "Rose", "Jill", "Jack"};
	for (int i=0; i<names.length; ++i) {
		myq.enqueue(names[i]); }
	for (int i=myq.size(); i>0; --i) {
//		System.out.println(myq.first());
		myq.dequeue();
	}
	LinkedQueue<String> myq2 = new LinkedQueue<String>();
	String[] names2 = {"Anna", "Paul", "Bob"};
	for (int i=0; i<names.length; ++i) {
		myq.enqueue(names[i]); }
	
	for (int i=0; i<names2.length; ++i) {
		myq2.enqueue(names2[i]); }
	
	myq.concatonate(myq2);
	lengthOfQueue = myq.size();
	for (int i=lengthOfQueue; i>0; --i) {
		System.out.println(myq.first());
		myq.dequeue(); }
	
	}
}
