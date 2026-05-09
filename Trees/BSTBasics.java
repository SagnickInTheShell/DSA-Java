/**
 * Binary Search Tree (BST) Basics
 * Topics: Insertion, Searching, Traversal
 */
public class BSTBasics {
    
    static class Node {
        int data;
        Node left, right;
        
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    private Node root;
    
    // Insert value
    public void insert(int value) {
        root = insertHelper(root, value);
    }
    
    private Node insertHelper(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.data) {
            node.left = insertHelper(node.left, value);
        } else {
            node.right = insertHelper(node.right, value);
        }
        return node;
    }
    
    // Search for value
    public boolean search(int value) {
        return searchHelper(root, value);
    }
    
    private boolean searchHelper(Node node, int value) {
        if (node == null) return false;
        if (value == node.data) return true;
        if (value < node.data) return searchHelper(node.left, value);
        return searchHelper(node.right, value);
    }
    
    // Inorder Traversal (Left, Root, Right)
    public void inorder() {
        inorderHelper(root);
        System.out.println();
    }
    
    private void inorderHelper(Node node) {
        if (node == null) return;
        inorderHelper(node.left);
        System.out.print(node.data + " ");
        inorderHelper(node.right);
    }
    
    public static void main(String[] args) {
        BSTBasics bst = new BSTBasics();
        
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        
        System.out.print("Inorder: ");
        bst.inorder();
        
        System.out.println("Search 40: " + bst.search(40));
        System.out.println("Search 25: " + bst.search(25));
    }
}
