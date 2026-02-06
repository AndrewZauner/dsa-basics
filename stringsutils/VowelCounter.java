package stringsutils;

import java.util.Scanner;

public class VowelCounter {
	 
	public static int countVowels(String s) {
	        int count = 0;
	        for (int i = 0; i < s.length(); i++)
	        {
	            if (s.charAt(i)== 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i'
	                    || s.charAt(i) == 'o' || s.charAt(i) == 'u')
	            {
	                count++;
	            }
	        }
	        return count;
	    }
	

	public static void main(String[] args) {
	        Scanner in = new Scanner(System.in);
	        System.out.print("Type an input: ");
	        String s = in.nextLine();

	        System.out.print(countVowels(s)+" vowels");
	    }
}
