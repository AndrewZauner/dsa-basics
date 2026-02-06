package recursion;

public class Factorial {

	/** Computes the factorial of the given (nonnegative) integer) */
	public static int factorial(int n) {
		System.out.println("This is a call with " + n);
		if (n == 0)
			return 1;                   // base case
		else
			return n * factorial(n-1);  // recursive case
	}

	public static void main(String[] args) 
	{
		System.out.println(factorial(5));
	}
}
