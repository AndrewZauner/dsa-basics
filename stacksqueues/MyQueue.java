package stacksqueues;

import java.util.ArrayList;

public class MyQueue<E> implements Queue<E> {
	private ArrayList<E> list = new ArrayList<>();
	public int size() {return list.size();}
	public boolean isEmpty() { return list.isEmpty();}
	public void enqueue(E element) { list.add(element); }
	public E first() { return list.get(0); }
	public E dequeue() { return list.remove(0); }

	public static void main(String[] args) {
		MyQueue<String> myq = new MyQueue<String>();
		
		String[] names = {"Rob", "Mike", "Rose", "Jill", "Jack"};
		for (int i=0; i<names.length; ++i) {
			myq.enqueue(names[i]); }
		for (int i=myq.size(); i>0; --i) {
			System.out.println(myq.dequeue());
		}
	}
}
