package trees;
import linkedlists.Position;

public class DocumentOutlineTree {
	LinkedBinaryTree<String> T = new LinkedBinaryTree<>();
	
	public DocumentOutlineTree() {
		Position<String> n0 = T.addRoot("Paper");
		Position<String> n1 = T.addLeft(n0, "1");
		Position<String> n2 = T.addRight(n0, "2");
		
		Position<String> n3 = T.addLeft(n1, "1.1");
		Position<String> n4 = T.addRight(n1, "1.2");
		
		Position<String> n5 = T.addLeft(n2, "2.1");
		Position<String> n6 = T.addRight(n2, "2.2");
		
//		Position<String> n7 = T.addLeft(n3, "1.1-1");
//		Position<String> n8 = T.addRight(n3, "1.1-2");
		
		Position<String> n9 = T.addLeft(n4, "1.2-1");
		Position<String> n10 = T.addRight(n4, "1.2-2");
		
//		Position<String> n11 = T.addLeft(n5, '3');
//		Position<String> n12 = T.addRight(n5, '-');
		
		Position<String> n13 = T.addLeft(n6, "2.2-1");
		Position<String> n14 = T.addRight(n6, "2.2-2");
	}

	public void printPreorder() {
		for (Position<String> p : T.preorder())
			System.out.println(p.getElement() + " ");
		System.out.println();
	}	
	public <E> void printPreorderIndent(Tree<E> T, Position<E> p, int d) {
		System.out.println(spaces(2*d) + p.getElement( ));	// indent based on d
		for (Position<E> c : T.children(p))
			printPreorderIndent(T, c, d+1);		// child depth is d+1
	}
	
	public void printPostorder() {
		for (Position<String> p : T.postorder())
			System.out.println(p.getElement() + " ");
		System.out.println();
	}
	public <E> void printPostorderIndent(Tree<E> T, Position<E> p, int d) {
		for (Position<E> c : T.children(p))
			printPostorderIndent(T, c, d+1);		// child depth is d+1
		System.out.println(spaces(2*d) + p.getElement( ));	// indent based on d
	}
	
	public void printInorder() {
		for (Position<String> p : T.inorder())
			System.out.println(p.getElement() + " ");
		System.out.println();
	}
	public <E> void printInorderIndent(BinaryTree<E> T, Position<E> p, int d) {
		if (T.left(p) != null) printInorderIndent(T, T.left(p), d+1);		// child depth is d+1
		System.out.println(spaces(2*d) + p.getElement( ));	// indent based on d
		if (T.right(p) != null) printInorderIndent(T, T.right(p), d+1);		// child depth is d+1
	}

	public String spaces(int n) {
		String ss = "";
		for (int i=0; i<n; ++i)
			ss += " ";	
		return ss;
	}
	
	//=====================================================================
	// The main function
	public static void main(String[] args) {
		DocumentOutlineTree doc = new DocumentOutlineTree();	// create an object
		System.out.println("----------------------------");
		doc.printPreorder();
		doc.printPreorderIndent(doc.T, doc.T.root(), 0);
		System.out.println("----------------------------");
		
		System.out.println("----------------------------");
		doc.printPostorder();
		doc.printPostorderIndent(doc.T, doc.T.root(), 0);
		System.out.println("----------------------------");
		
		System.out.println("----------------------------");
		doc.printInorder();
		doc.printInorderIndent(doc.T, doc.T.root(), 0);
		System.out.println("----------------------------");
	}
}
