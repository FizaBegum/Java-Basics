import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

public class BinaryTree {  
    Node root;

    // Insert node (Level Order Insertion for simplicity)
    public void insert(int value) {
        Node newNode = new Node(value);
        if (root == null) {
            root = newNode;
            return;
        }

        java.util.Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();

            if (temp.left == null) {
                temp.left = newNode;
                break;
            } else {
                queue.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = newNode;
                break;
            } else {
                queue.add(temp.right);
            }
        }
    }

    // Traversals
    public void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public void preorder(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    public void levelOrder(Node node) {
        if (node == null) return;
        java.util.Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");
            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
    }

    // Search
    public boolean search(Node node, int key) {
        if (node == null) return false;
        if (node.data == key) return true;
        return search(node.left, key) || search(node.right, key);
    }

    // Height of tree
    public int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // Count nodes
    public int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    // Find Min Value
    public int minValue(Node node) {
        if (node == null) return Integer.MAX_VALUE;
        int leftMin = minValue(node.left);
        int rightMin = minValue(node.right);
        return Math.min(node.data, Math.min(leftMin, rightMin));
    }

    // Find Max Value
    public int maxValue(Node node) {
        if (node == null) return Integer.MIN_VALUE;
        int leftMax = maxValue(node.left);
        int rightMax = maxValue(node.right);
        return Math.max(node.data, Math.max(leftMax, rightMax));
    }

    // Main method
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Insert nodes
        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        tree.insert(60);

        System.out.println("Inorder Traversal: ");
        tree.inorder(tree.root);
        System.out.println("\nPreorder Traversal: ");
        tree.preorder(tree.root);
        System.out.println("\nPostorder Traversal: ");
        tree.postorder(tree.root);
        System.out.println("\nLevel Order Traversal: ");
        tree.levelOrder(tree.root);

        System.out.println("\n\nSearch 50: " + tree.search(tree.root, 50));
        System.out.println("Search 100: " + tree.search(tree.root, 100));

        System.out.println("Height of tree: " + tree.height(tree.root));
        System.out.println("Total nodes: " + tree.countNodes(tree.root));
        System.out.println("Minimum value: " + tree.minValue(tree.root));
        System.out.println("Maximum value: " + tree.maxValue(tree.root));
    }
}
