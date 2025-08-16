class Node {
    int data;
    Node left, right;
    
    public Node(int item) {
        data = item;
        left = right = null;
    }
}

class BST {
    Node root;
    
    BST() {
        root = null;
    }
    
    void insert(int data) {
        root = insertRec(root, data);
    }
    
    Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        
        if (data < root.data)
            root.left = insertRec(root.left, data);
        else if (data > root.data)
            root.right = insertRec(root.right, data);
            
        return root;
    }
    
    void inorder() {
        inorderRec(root);
    }
    
    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }
}

public class BinaryTree {
    public static void main(String[] args) {
        BST tree = new BST();
        int[] elements = {10, 15, 21, 17, 19, 9, 23, 29, 4, 13};
        
        for (int num : elements) {
            tree.insert(num);
        }
        
        System.out.println("Inorder traversal of the BST:");
        tree.inorder();
    }
}