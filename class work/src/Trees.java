// Node class for Binary Tree
class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class Trees {
    TreeNode root;

    // Insert into BST
    TreeNode insert(TreeNode root, int data) {
        if(root == null) {
            root = new TreeNode(data);
            return root;
        }
        if(data < root.data)
            root.left = insert(root.left, data);
        else if(data > root.data)
            root.right = insert(root.right, data);
        return root;
    }

    // Inorder traversal (Left-Root-Right)
    void inorder(TreeNode root) {
        if(root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Preorder traversal (Root-Left-Right)
    void preorder(TreeNode root) {
        if(root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder traversal (Left-Right-Root)
    void postorder(TreeNode root) {
        if(root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // Search node
    boolean search(TreeNode root, int data) {
        if(root == null) return false;
        if(root.data == data) return true;
        if(data < root.data)
            return search(root.left, data);
        return search(root.right, data);
    }

    // Height of tree
    int height(TreeNode root) {
        if(root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    // Delete node (from previous code)
    TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
        if(key < root.data)
            root.left = deleteNode(root.left, key);
        else if(key > root.data)
            root.right = deleteNode(root.right, key);
        else {
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;
            TreeNode succ = minValueNode(root.right);
            root.data = succ.data;
            root.right = deleteNode(root.right, succ.data);
        }
        return root;
    }

    TreeNode minValueNode(TreeNode node) {
        while(node.left != null) node = node.left;
        return node;
    }

    public static void main(String[] args) {
        Trees tree = new Trees()  ;

        // Insert nodes
        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 70);

        System.out.print("Inorder: ");
        tree.inorder(tree.root);  // 20 30 40 50 70
        System.out.println();

        System.out.print("Preorder: ");
        tree.preorder(tree.root);  // 50 30 20 40 70
        System.out.println();

        System.out.print("Postorder: ");
        tree.postorder(tree.root);  // 20 40 30 70 50
        System.out.println();

        System.out.println("Height: " + tree.height(tree.root));  // 3

        System.out.println("Search 40: " + tree.search(tree.root, 40));  // true

        // Delete 30
        tree.root = tree.deleteNode(tree.root, 30);
        System.out.print("After delete 30 (Inorder): ");
        tree.inorder(tree.root);  // 20 40 50 70
    }
}
