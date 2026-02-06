package basics;

public class ShowParameters {
    
	public static void show(int a, int b, int c) 
	{
		System.out.println("The first parameter is " + a + ".");
		System.out.println("The second parameter is " + b + ".");
		System.out.println("The third parameter is " + c + ".");
	}
	
	public static void show(double a, double b, double c) 
	{
		System.out.println("The first parameter is " + a + ".");
		System.out.println("The second parameter is " + b + ".");
		System.out.println("The third parameter is " + c + ".");
	}

    
//	public static <A, B, C> void show(A a, B b, C c) 
//    {
//		System.out.println("The first parameter is " + a + ".");
//		System.out.println("The second parameter is " + b + ".");
//		System.out.println("The third parameter is " + c + ".");
//    }
	
    public static void main(String[] args) 
    {
    	show(1, 7, 3);
    }
}
