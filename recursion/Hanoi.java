package recursion;

public class Hanoi {
		private static long total=0;
		public static void main(String[] args) {
		int n=64;
			hanoi(n,1,2,3);
			System.out.println("For " + n + " disks, it takes " + total + " moves");
		}
		
		public static void hanoi(int n, int a, int b, int c) {
			total++;
			if(n==1)
				;
			else {
				hanoi(n-1,a,c,b);
				hanoi(n-1,b,a,c);
			}
		}
}
