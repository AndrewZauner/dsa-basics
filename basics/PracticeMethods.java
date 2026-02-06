package basics;

public class PracticeMethods {
float limit = 0;
double balance = 0;

	public static boolean isMultiple(int n, int m) {
	return n%m==0;
}
	public void updateLimit(float newLimit) {
	limit = newLimit;
}
	public static boolean areDistinct(int A[]) {
		for(int i=0;i<A.length;i++) {
			for(int j=i+1; j<A.length;j++)
				if(A[j] == A[i])
					return false;}
		return true;}
	
	public  void makePayment(int amount) throws IllegalArgumentException {
		if(amount < 0)
			throw new IllegalArgumentException("Payment must be positive!");
		balance -= amount;
	}
	
public static void main(String[ ] args) {
System.out.println("isMultiple stuff");
System.out.println(isMultiple(91,10));
int A[] = {1,3,4,3,3,24,432};
System.out.println("areDistinct stuff");
System.out.println(areDistinct(A));
int B[] = {1,3,4,5,6,7,24,432};
System.out.println(areDistinct(B));
}
}
