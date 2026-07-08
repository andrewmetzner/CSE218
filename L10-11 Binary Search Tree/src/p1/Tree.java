package p1;

import java.util.Optional;

public class Tree {
	private Node root;
	
	public Tree() {
		root = null;
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	public Optional<Node> find(int key) { // assume the tree not empty
		Node current = root; // start from the root
		while(current.iData != key) { // while no match found
			
			if (key < current.iData) { // go left
				current = current.leftChild;
			} else {
				current = current.rightChild;
			}
			
			if (current == null) {
				return Optional.ofNullable(null);
			}
		}
		return Optional.of(current); // found it
	}
	
	public Node minimum() {
		Node current;
		Node last = null;
		current = root;
		while (current != null) {
			last = current;
			current = current.leftChild;
		}
		return last;
	}
	
	public Node maximum() {
		Node current;
		Node last = null;
		current = root;
		while (current != null) {
			last = current;
			current = current.rightChild;
		}
		return last;
	}
	
	public void insert(int id, double dd) {
		Node newNode = new Node(); // create new node 
		newNode.iData = id; // set values to the new node
		newNode.dData = dd;
		
		if(root == null) { // is tree empty?
			root = newNode;
		} else {
			Node current = root;
			Node parent;
			while (true) {
				parent = current;
				if (id < current.iData) { // go Left
					current = current.leftChild;
					if (current == null) { // end of the line
						parent.leftChild = newNode;
						return;
					}
				} else { // go right
					current = current.rightChild;
					if (current == null) { // end of the line
						parent.rightChild = newNode;
						return;
					}
				}
			}
		}
	}
}
