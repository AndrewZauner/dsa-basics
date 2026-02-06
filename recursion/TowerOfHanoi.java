package recursion;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.lang.Math;

public class TowerOfHanoi {
   static int count = 0;
	static ArrayList<Integer> A = new ArrayList<Integer>();
	static ArrayList<Integer> B = new ArrayList<Integer>();
	static ArrayList<Integer> C = new ArrayList<Integer>();
	public static void tower(int n, ArrayList<Integer> a2, ArrayList<Integer> c2, ArrayList<Integer> b2) {
    	count++;

      	for(int i=n; i>0; i--)
      		A.add(i);

      	int tempstorage = 0;
    	if(n==1) {
    		count++;
    	    System.out.println("Move " + count + " " + A + " to " + C);
    	    tempstorage = A.size()-1;
    	    A.remove(A.size()-1);
    	    C.add(tempstorage);    
    		return;
    	}
		System.out.print("A:");
    	for(int a=0; a<A.size(); a++)
    		System.out.print(A.get(a)+" ");
   	  	System.out.println();
    	
    		System.out.println("B:");
    	  	for(int b=0; b<B.size(); b++)
        	System.out.print(B.get(b)+" ");   	  	
        	
    		System.out.println("C:");
    	  	for(int c=0; c<C.size(); c++)
            	System.out.print(C.get(c)+" ");

    tower(n-1, A, B, C);
    tower(n-1, B, C, A);
    }
	  public static void main(String[] args) {	
		  TowerOfHanoi test = new TowerOfHanoi();
		  tower(3, A, C, B);
	  }
}
