package stringsutils;

public class InnerProduct {
		public static int getInnerProduct( int a[], int b[] ) {
		if (a.length != b.length) throw new IllegalArgumentException("Must be the same length!");
		int answer = 0;
		for(int i =0; i< a.length; i++ )
		{
		answer +=( a[i]*b[i] );
		}
		return answer;
		}

	public static void main(String[] args){

	    int[] a = { 3, 1, 2, 2, 7, 4, 8 };
	    int[] b = { 9, 2, 6, 3, 7, 11, 3 };
	 
	   System.out.print(getInnerProduct(a, b));
	}
}
