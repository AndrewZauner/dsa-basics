package stacksqueues;

/** Simplified test of matching delimiters in a string. */
public class MatchDelimiters {

	/** Tests if delimiters in the given expression are properly matched. */
	public static boolean isMatched(String expression) {
		final String opening  = "({[";                // opening delimiters
		final String closing  = ")}]";                // respective closing delimiters
		Stack<Character> buffer = new ArrayStack<>();
		
		for (char c : expression.toCharArray()) {
			if (opening.indexOf(c) != -1)               // this is a left delimiter
				buffer.push(c);
			else if (closing.indexOf(c) != -1) {        // this is a right delimiter
				if (buffer.isEmpty()) return false;				
				char c1 = buffer.pop();
				if (closing.indexOf(c) != opening.indexOf(c1)) 
					return false;                           // mismatched delimiter
			}
		}
		return buffer.isEmpty();     
	}

	final static String[] valid = {
			"()(()){([()])}",
			"( ) ( ( ) ) {( [ ( )  ] ) } ",
			"(3) (3 + (4 - 5) ) {( [ ( )  ] ) } ",
			"((()(()){([()])}))",
			"[(5+x)-(y+z)]"
	};

	final static String[] invalid = {
			")(()){([()])}",
			"({[])}",
			"("
	};

	public static void main(String[] args) {

		for (String s : valid)
			if (isMatched(s))
				System.out.println("Correct: " + s);
			else
				System.out.println("Incorrect: " + s);

		for (String s : invalid)
			if (isMatched(s))
				System.out.println("Correct: " + s);
			else
				System.out.println("Incorrect: " + s);

	}
}
