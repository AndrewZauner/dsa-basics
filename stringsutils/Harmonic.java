package stringsutils;

public class Harmonic {
	public static double harmonic(double n) {
		if (n == 0)
			throw new IllegalArgumentException ("Cannot be 0!");
		if (n == 1)
			return 1;          
		else
			return (1.0/n) + harmonic(n-1);  
	}

	public static void main(String[] args) 
	{
		System.out.println(harmonic(5));
	}
}
