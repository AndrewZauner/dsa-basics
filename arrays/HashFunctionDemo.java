package arrays;

public class HashFunctionDemo {
	public static void main(String[] args) {
		int[] x = new int[] {12, 44, 13, 88, 23, 94, 11, 39, 20, 16, 5};
		for(int i=0;i<x.length;i++) {
			System.out.println(x[i]+" "+(3*x[i]+5)%11);
	}
		
	}
}
