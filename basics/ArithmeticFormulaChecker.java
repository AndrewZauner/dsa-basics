package basics;

import java.util.Scanner;

public class ArithmeticFormulaChecker {
	public static int a;
	public static int b;
	public static int c;

	static Scanner inputA = new Scanner(System.in);{
	    System.out.println("Enter the first integer: ");
	    a = inputA.nextInt();
	}
	static Scanner inputB = new Scanner(System.in);{
	    System.out.println("Enter the second integer: ");
	    b = inputB.nextInt();
	}
	static Scanner inputC = new Scanner(System.in);{
	    System.out.println("Enter the third integer: ");
	    c = inputC.nextInt();
	}
	
	public static void arithmetic(){
	if (a + b == c || a - b == c || a * b == c || a / b == c ||
			a == b + c || a == b - c || a == b * c || a == b / c){
		System.out.println("Can be used in an arithmetic formula in the given order");
	}
	else {
		System.out.println("Cannot be used in an arithmetic formula in the given order");
	}
	}
	
	public static void main(String[ ] args) {		
		ArithmeticFormulaChecker tester = new ArithmeticFormulaChecker();
		tester.arithmetic();
	}
}
