package trees;
import linkedlists.Position;

public class TreeDrawing {
	LinkedBinaryTree<Point<Integer,Integer>> T = new LinkedBinaryTree<>();
	
	//---------------- nested Point class ----------------
	protected static class Point<X,Y> {
		private int id = 0;
		private X x;
		private Y y;

		public Point(int id0, X x0, Y y0) {
			id = id0;
			x = x0;
			y = y0;
		}
		
		public int getID() { return id; }
		public X getX() { return x; }
		public Y getY() { return y; }
		public void setX(X x0 ) { x = x0; }
		public void setY(Y y0 ) { y = y0; }
		
	} //----------- end of nested Point class -----------
	
	public TreeDrawing() {
		Position<Point<Integer,Integer>> n0 = T.addRoot(new Point<>(0,0,0));
		Position<Point<Integer,Integer>> n1 = T.addLeft(n0, new Point<>(1,0,0));
		Position<Point<Integer,Integer>> n2 = T.addRight(n0, new Point<>(2,0,0));
		
		Position<Point<Integer,Integer>> n3 = T.addLeft(n1, new Point<>(3,0,0));
		Position<Point<Integer,Integer>> n4 = T.addRight(n1, new Point<>(4,0,0));
		
//		Position<Point<Integer,Integer>> n5 = T.addLeft(n2, new Point<>(5,0,0));
//		Position<Point<Integer,Integer>> n6 = T.addRight(n2, new Point<>(6,0,0));
//		
//		Position<Point<Integer,Integer>> n7 = T.addLeft(n3, new Point<>(7,0,0));
//		Position<Point<Integer,Integer>> n8 = T.addRight(n3, new Point<>(8,0,0));
//		
//		Position<Point<Integer,Integer>> n9 = T.addLeft(n4, new Point<>(9,0,0));
//		Position<Point<Integer,Integer>> n10 = T.addRight(n4, new Point<>(10,0,0));
//		
//		Position<Point<Integer,Integer>> n11 = T.addLeft(n5, new Point<>(11,0,0));
//		Position<Point<Integer,Integer>> n12 = T.addRight(n5, new Point<>(12,0,0));
//		
//		Position<Point<Integer,Integer>> n15 = T.addLeft(n7, new Point<>(15,0,0));
//		Position<Point<Integer,Integer>> n16 = T.addRight(n7, new Point<>(16,0,0));
//		
//		Position<Point<Integer,Integer>> n19 = T.addLeft(n9, new Point<>(19,0,0));
//		Position<Point<Integer,Integer>> n20 = T.addRight(n9, new Point<>(20,0,0));
//		
//		Position<Point<Integer,Integer>> n25 = T.addLeft(n12, new Point<>(25,0,0));
//		Position<Point<Integer,Integer>> n26 = T.addRight(n12, new Point<>(26,0,0));
	}

	public void printPreorder() {
		for (Position<Point<Integer,Integer>> p : T.preorder())
			System.out.println(p.getElement().getID() + " (" + 
		                       p.getElement().getX() + "," +
		                       p.getElement().getY() + ")");
		System.out.println();
	}
	
	// Defines geometry for an inorder layout of subtree of a binary tree.
	public int layout(BinaryTree<Point<Integer,Integer>> T, Position<Point<Integer,Integer>> p, int d, int x) {
		if (T.left(p) != null)
			x = layout(T, T.left(p), d+1, x);     // resulting x will be increased
		p.getElement().setX(x++);                      // post-increment x
		p.getElement().setY(d);
		if (T.right(p) != null)
			x = layout(T, T.right(p), d+1, x);    // resulting x will be increased
		return x;
	}
	
	//=====================================================================
	// The main function
	public static void main(String[] args) {
		TreeDrawing plot = new TreeDrawing();
		plot.printPreorder();		
		plot.layout(plot.T, plot.T.root(), 0, 0);
		plot.printPreorder();
	}
}
