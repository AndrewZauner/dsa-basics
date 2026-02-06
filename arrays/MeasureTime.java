package arrays;

public class MeasureTime {
	public static String repeat1(char c, int n) {
		String answer = "";
		for (int j = 0; j<n; j++)
			answer += c;
		return answer;}
	public static String repeat2(char c, int n) {
		StringBuilder sb = new StringBuilder();
		for (int j = 0; j<n; j++)
			sb.append(c);
		return sb.toString();
	}
	public static void main(String[] args) {
		char c = 'z';
		int n = 100000;
		long startTime1 = System.currentTimeMillis( );
		repeat1(c, n);
		long endTime1 = System.currentTimeMillis( );
		long elapsed1 = endTime1 - startTime1;
		System.out.println("Running time for repeat 1: " + elapsed1);
		long startTime2 = System.currentTimeMillis( );
		repeat2(c, n);
		long endTime2 = System.currentTimeMillis( );
		long elapsed2 = endTime2 - startTime2;
		System.out.println("Running time for repeat 2: " + elapsed2);
	}
}
