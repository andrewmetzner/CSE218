package p1;

import java.util.Optional;

public class Demo {

	public static void main(String[] args) {
		Tree myTree = new Tree();
		
		myTree.insert(10, 10.1);
		myTree.insert(30, 30.1);
		myTree.insert(20, 20.1);
		myTree.insert(50, 50.1);
		myTree.insert(0, 0.1);
		myTree.minimum().displayNode();
		myTree.maximum().displayNode();
		
//		myTree.find(5).displayNode(); // return null pointer
//		Node nodeFound = myTree.find(100);
//		if (nodeFound != null) {
//			nodeFound.displayNode();
//		} else {
//			System.out.println("Not found");
//		}
		
		Optional<Node> result = myTree.find(100);
		if(result.isEmpty()) {
			System.out.println("no node contains the key");
		} else {
			result.get().displayNode();
		}
	}

}
