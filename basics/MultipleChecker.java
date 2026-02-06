package basics;

public class MultipleChecker {
	public long n;
	public long m;
	public MultipleChecker(long number, long multiple){
		n = number;
		m = multiple;
	}
	public boolean isMultiple(){
		for (int i = 0; i < n; i++) {
			if (m*i==n)
				return true;}
		return false;
	}
	
	public static void main(String[] args) {
	MultipleChecker[] test = new MultipleChecker[3];
    test[0] = new MultipleChecker(21, 3);
    test[1] = new MultipleChecker(3102, 10);  
    test[2] = new MultipleChecker(1023300, 10233);
    for (MultipleChecker t : test) {
    	System.out.println(t.isMultiple());
    }
	}
}
