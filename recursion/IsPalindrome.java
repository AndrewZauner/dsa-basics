package recursion;

import java.util.Scanner;

public class IsPalindrome {
	public static boolean isPalindrome(String s) {
        if(s.length() == 0 || s.length() == 1)
            return true; 
        if(s.charAt(0) == s.charAt(s.length()-1))
        return isPalindrome(s.substring(1, s.length()-1));
        return false;
    }

    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Type a string:");
        String string = input.nextLine();
        if(isPalindrome(string))
            System.out.println("Is a palindrome");
        else
            System.out.println("Not a palindrome");
    }
}
