package mapspriorityqueues;

public class MyComparator {
	  public static int getOnes(int a) {
	   
		  int count = 0;
		  String temp = Integer.toBinaryString(a);
		  for(int i=0;i<temp.length();i++) {
			  if(temp.charAt(i) == '1') {
				  count++;}
			  }
		  return count;
	  }
		  public static int compare(int a, int b) {
			  
		    int compareA = getOnes(a);
		    int compareB = getOnes(b);
			  if (compareA < compareB) return -1;
		    else if (compareA == compareB) return 0;
		    else return 1;
		    
		  }
			
		  public static void main(String[] args) {
		
		int a = 8;
		int b = 3;
		
		System.out.println("Number of ones in the binary representation of " + a + ":");
		System.out.println(MyComparator.getOnes(a));
		System.out.println("Number of ones in the binary represenation of " + b + ":");
		System.out.println(MyComparator.getOnes(b)+"\n");
				
		    System.out.println(MyComparator.compare(a, b) < 0);
		    System.out.println(MyComparator.compare(a, b) == 0);
		    System.out.println(MyComparator.compare(a, b) > 0);	
		  }
		}

