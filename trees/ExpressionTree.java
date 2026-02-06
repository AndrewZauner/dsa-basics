package trees;
import linkedlists.Position;

public class ExpressionTree {
	LinkedBinaryTree<String> T = new LinkedBinaryTree<>();
	
	public ExpressionTree() {
		// Example 1: ((2*(10-1)) + (3*20))
//		Position<String> n0 = T.addRoot("+");
//		Position<String> n1 = T.addLeft(n0, "*");
//		Position<String> n2 = T.addRight(n0, "*");
//		
//		Position<String> n3 = T.addLeft(n1, "2");
//		Position<String> n4 = T.addRight(n1, "-");
//		
//		Position<String> n5 = T.addLeft(n2, "3");
//		Position<String> n6 = T.addRight(n2, "20");
//		
//		Position<String> n9 = T.addLeft(n4, "10");
//		Position<String> n10 = T.addRight(n4, "1");
//		
		Position<String> n0 = T.addRoot("+");
		Position<String> n1 = T.addLeft(n0, "%");
		Position<String> n2 = T.addRight(n0, "10");
		
		Position<String> n3 = T.addLeft(n1, "*");
		Position<String> n4 = T.addRight(n1, "5");
		


		
		Position<String> n9 = T.addLeft(n3, "4");
		Position<String> n10 = T.addRight(n3, "7");


		// Example 2: ((((3+1)*3)/((9-5)+2))-((3*(7-4))+6))		
//		Position<String> n0 = T.addRoot("-");
//		Position<String> n1 = T.addLeft(n0, "/");
//		Position<String> n2 = T.addRight(n0, "+");
//		
//		Position<String> n3 = T.addLeft(n1, "*");
//		Position<String> n4 = T.addRight(n1, "+");
//		
//		Position<String> n5 = T.addLeft(n2, "*");
//		Position<String> n6 = T.addRight(n2, "6");
//		
//		Position<String> n7 = T.addLeft(n3, "+");
//		Position<String> n8 = T.addRight(n3, "3");
//		
//		Position<String> n9 = T.addLeft(n4, "-");
//		Position<String> n10 = T.addRight(n4, "2");
//		
//		Position<String> n11 = T.addLeft(n5, "3");
//		Position<String> n12 = T.addRight(n5, "-");
//		
//		Position<String> n15 = T.addLeft(n7, "3");
//		Position<String> n16 = T.addRight(n7, "1");
//		
//		Position<String> n19 = T.addLeft(n9, "9");
//		Position<String> n20 = T.addRight(n9, "5");
//		
//		Position<String> n25 = T.addLeft(n12, "7");
//		Position<String> n26 = T.addRight(n12, "4");
	}

	public void printPreorder() {
		for (Position<String> p : T.preorder())
			System.out.print(p.getElement() + " ");
		System.out.println();
	}
	
	public void printPostorder() {
		for (Position<String> p : T.postorder())
			System.out.print(p.getElement() + " ");
		System.out.println();
	}
	public void printInorder() {
		for (Position<String> p : T.inorder())
			System.out.print(p.getElement() + " ");
		System.out.println();
	}
	
	// Prints parenthesized representation of subtree of T rooted at p. 
	public void parenthesize(BinaryTree<String> T, Position<String> p) {		
		if (T.isInternal(p)) {
			System.out.print("(");
			parenthesize(T, T.left(p));
			System.out.print(p.getElement());
			parenthesize(T, T.right(p));
			System.out.print(")");
		} else {
			System.out.print(p.getElement());
		} 			 
	}
	
	// Evaluate the values of the expression. 
	private String compute(String x, String op, String y) {
		int x0 = Integer.parseInt(x);  ;
		int y0 = Integer.parseInt(y);  ;
		
		if (op == "+") return String.valueOf(x0+y0);
		else if (op == "-") return String.valueOf(x0-y0);
		else if (op == "*") return String.valueOf(x0*y0);
		else if (op == "/") return String.valueOf(x0/y0);
		else if (op == "%") return String.valueOf(x0%y0);
		else return String.valueOf(0);
	}
	public String evaluate(BinaryTree<String> T, Position<String> p) {		
		if (T.isExternal(p)) {
			return p.getElement();
		} else {
			String x = evaluate(T, T.left(p));
			String y = evaluate(T, T.right(p));
			String op = p.getElement();
			return compute(x, op, y);
		}
	}
	
	//=====================================================================
	// The main function
	public static void main(String[] args) {
		ExpressionTree expr = new ExpressionTree();
		expr.printPreorder();
		expr.printPostorder();
		expr.printInorder();
		
		expr.parenthesize(expr.T, expr.T.root());
		System.out.println();
		
		String result = expr.evaluate(expr.T, expr.T.root());
		System.out.println("result = " + result);
	}
}
