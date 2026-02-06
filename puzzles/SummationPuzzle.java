package puzzles;

public class SummationPuzzle {

	// Constructors
	public SummationPuzzle() {
		Stack<Integer> result = new ArrayStack<Integer>();			
		Queue<Integer> digits = new ArrayQueue<Integer>();			
		for (int i=0; i<=9; ++i)
			digits.enqueue(i);
		
		solvePuzzle(3, result, digits);
	}

	// Methods
	private void solvePuzzle(int k, 
			                 Stack<Integer> S, 
			                 Queue<Integer> U) {
		if (k == 0) {
			checkS(S);
		} else {
			for (int i=0; i<U.size(); ++i)
			{
				S.push(U.dequeue());
				solvePuzzle(k-1, S, U);
				U.enqueue(S.pop());
			}
		}
	}
	
	private void checkS(Stack<Integer> S) {
		int c = S.pop();
		int b = S.pop();
		int a = S.pop();

		// Test cbb + ba = abc
		int n0 = c*100 + b*10 + b;
		int n1 = b*10 + a;
		int n2 = a*100 + b*10 + c;
		
		//if (n0 + n1 == n2)	
			System.out.println("a b c = " + 
		            Integer.toString(a) + " " +
					Integer.toString(b) + " " +
					Integer.toString(c));
				
		S.push(a);
		S.push(b);
		S.push(c);
	}
	
	// Main function
	public static void main(String[] args) 
	{
		SummationPuzzle sp = new SummationPuzzle();
	}
}
