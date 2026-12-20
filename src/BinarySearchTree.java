import java.util.Scanner;

public class BinarySearchTree {

    // Node class
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Insert a value into the BST
    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Find the node with the minimum value in a subtree (Inorder Successor)
    public static Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // Delete a value from the BST
    public static Node delete(Node root, int value) {
        if (root == null) {
            return null;
        }

        if (value < root.data) {
            root.left = delete(root.left, value);
        } else if (value > root.data) {
            root.right = delete(root.right, value);
        } else {
            // Case 1: Leaf node (no children)
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2: Node with one child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Case 3: Node with two children
            // Find the inorder successor (smallest value in the right subtree)
            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }

        return root;
    }

    // Inorder Traversal: Left -> Root -> Right
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Preorder Traversal: Root -> Left -> Right
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Node root = null;

        // Read number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        // Insert elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();

            // Insert value into the BST.
            root = insert(root, value);
        }

        // Display initial tree with inorder and preorder
        System.out.println("\nInitial BST:");

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        // Case 1: Delete a leaf node (20)
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();

        // Delete the leaf node.
        root = delete(root, leafValue);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 2: Delete a node with one child (60)
        System.out.print("\n\nEnter a node with one child to delete: ");
        int oneChildValue = input.nextInt();

        // Delete the node with one child.
        root = delete(root, oneChildValue);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 3: Delete a node with two children (70)
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();

        // Delete the node with two children.
        root = delete(root, twoChildrenValue);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        inorder(root);

        // Display final tree
        System.out.println("\n\nFinal BST:");

        System.out.print("Preorder: ");
        preorder(root);

        input.close();
    }
}