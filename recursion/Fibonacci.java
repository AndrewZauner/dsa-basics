package recursion;

public class Fibonacci {

	/** Returns the nth Fibonacci number (inefficiently). */
	public static long fibonacciBad(int n) {
		if (n <= 1)
			return n;
		else
			return fibonacciBad(n-2) + fibonacciBad(n-1);
	}

	/** Returns array containing the pair of Fibonacci numbers, F(n) and F(n-1). */
	public static long[] fibonacciGood(int n) {
		if (n <= 1) {
			long[] answer = {n, 0};
			return answer;
		} else {
			long[] temp = fibonacciGood(n - 1);
			long[] answer = {temp[0] + temp[1], temp[0]};
			return answer;
		}
	}

	public static void main(String[] args) {
		int f = 40;
		System.out.println("Compute Fibonacci : " + f);
		long startTime = System.currentTimeMillis();
		long a = fibonacciBad(f);
		long endTime = System.currentTimeMillis();
		System.out.println("bad method : " + a + ", " + (endTime - startTime) + " ms.");
		startTime = System.currentTimeMillis();
		long[] b = fibonacciGood(f);
		endTime = System.currentTimeMillis();
		System.out.println("good method : " + b[0] + ", " + (endTime - startTime) + " ms.");
	}
}
