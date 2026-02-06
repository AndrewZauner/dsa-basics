package recursion;

public class RecursiveMax {
	public static int recursiveMax(int[] a, int length) {
		if (length == 1)
			return a[0];
		return max(recursiveMax(a, length - 1), a[length-1]);
	}
	public static int max(int n1, int n2) { 
	    if (n1>n2) return n1;
	    return n2;
	    }
	public static void main(String[] args) {
		int[] test = {1, 5, 9, 10, 19, 4, 27, 2};
		int max = recursiveMax(test, test.length);
		System.out.println(max);
	}
}
