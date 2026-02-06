package recursion;

import java.util.Scanner;

public class Divider {
	static int count = 0;
	public static void dividerCount(int i) {

		int currentNumber = i;
		if (currentNumber < 2)
			System.out.print(count);
		else {
			count++;
			dividerCount(currentNumber/2);}
	}
	public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Type an input: ");
        int n = in.nextInt();
        if (n < 2)
        	throw new IllegalArgumentException("Must be a positive integer greater than 2!");
        
        dividerCount(n);
        	
	}
	
}
