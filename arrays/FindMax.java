package arrays;

public class FindMax {
    
	// Returns the maximum value of a nonempty array of numbers. 
	public static double arrayMax(double[ ] data) {
		int n = data.length;
		double currentMax = data[0];   // assume first entry is biggest (for now)
		int j = 1;
		while (j < n) {	               // consider all other entries
			if (data[j] > currentMax)  // if data[j] is biggest thus far...
				currentMax = data[j];  // record it as the current max
			j++;
		}
		return currentMax;
	}
}
