package stacksqueues;
import java.util.ArrayList;

public class ArrayListStack  {
ArrayList<Integer> i;
int top; 

public ArrayListStack() {
i = new ArrayList<Integer> (5);
top = -1;
}
public void push(int e) {
	top++;
	if(top!=5) {
		i.add(top, e);
	}
	else {
		throw new IllegalStateException("Capacity limit reached");	
	}
}
public int pop() {
	int j = -1;
	if(top!=-1) {
		j = i.get(top);
		top--;
	}
	else {
		throw new IllegalStateException("Empty");}
	return j;
}
public boolean isEmpty() {
	return top==-1;
}
}
