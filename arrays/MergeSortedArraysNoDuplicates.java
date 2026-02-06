package arrays;

public class MergeSortedArraysNoDuplicates {
	public static int[] noDuplicates(int[] A, int [] B, int n, int m) {
		int[] answer = new int[n+m];
		int i = 0;
		int j = 0;
		int k = 0;
		while(i<n && j<m && answer.length !=0) {
			if(A[i] < B[j] && A[i] != answer[answer.length-1])
				answer[k++] = A[i++];
			else if(A[i] > B[j] && B[j] != answer[answer.length-1])
				answer[k++] = B[j++];
			else if(A[i] == answer[answer.length-1])
				i++;
			else
				j++;
		}
		while (i<n) {
			answer[k++] = A[i++];}
		while (j<m) {
			answer[k++] = B[j++];
		}
		int count=0;
		int end=answer.length;
		while(answer[end] == 0) {
			end--;
			count++;
		}
		return answer;
			
		}
	public static void main(String[] args) {
		int[] exampleA = {1, 2, 3, 4, 6};
		int[] exampleB = {6, 7, 8, 9, 10};
		int[] result = noDuplicates(exampleA, exampleB, exampleA.length, exampleB.length);
		for(int i=0;i<result.length-1;i++)
				System.out.println(result[i]);
	}
}
