package arrays;

public class ArrayDistinctChecker {
	static boolean areDistinct = true;
	public static void theArray(float[] floats) {
		for (int j = 0; j < floats.length; j++) {
			for (int k = j + 1; k < floats.length; k++) {
				if (k != j && floats[k] == floats[j])
					areDistinct = false;
			}
		}
		if (areDistinct)
			System.out.println("All numbers are different from each other!");
		else
			System.out.println("All numbers are not different from each other!");
			
		}
			
	public static void main(String[] args) {
	float[] testArray1 = new float[] {
			2.5f, 9.9f, 32.1f, 3.01f, 92.00f, 6.78f};
	theArray(testArray1);
	float[] testArray2 = new float[] {
			2.39f, 10.3f, 9.87f, 10.3f, 1.05f, 44.2f};
	theArray(testArray2);
	}
}
