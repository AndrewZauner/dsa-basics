package sortingsearching;

public class MySort {
	public void insertionSort(int[ ] data) {
		int n = data.length;
		for (int k = 1; k < n; k++) {	// begin with second character
			int cur = data[k];			// time to insert cur=data[k]
			int j = k;		        	// find correct index j for cur
			while (j > 0 && data[j-1] > cur) {		// thus, data[j-1] must go after cur
				data[j] = data[j-1];				// slide data[j-1] rightward
				j--;					// and consider previous j for cur
			}
			data[j] = cur;				// this is the proper place for cur
		}
	}
	
	public void printArray(int[ ] data) {
		int n = data.length;
		for (int k = 0; k < n; k++) {
			System.out.print(data[k]+" ");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		int[] a = {7,8,2,3,1,9}; 
		MySort b = new MySort();
		
		b.printArray(a);
		
		b.insertionSort(a);
		b.printArray(a);		
	}
}
