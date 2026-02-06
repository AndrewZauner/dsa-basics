package sets;

import java.util.Arrays;   
public class ThreeWayDisjointness {
	
	public static void main(String args[]) { 
	int[] A = {1,2,3,4,5};
	int[] B = {6,7,8,9,1};
	int[] C = {11,12,1,14,15};
	int n = A.length;
	int[] d = new int[3*n];
	for (int i=0; i<n; i++)
		d[i] = A[i];
	for (int i=0; i<n; i++)
		d[n+i] = B[i];
	for (int i=0; i<n; i++)
		d[2*n+i] = C[i];
	
	Arrays.sort(d);
	
	for (int i=0; i<d.length-1
		; i++)
		if (d[i] == d[i+1] && d[i] == d[i+2])
			System.out.println("False");
		else
			System.out.println("True");

	
				
	
	
}
}
