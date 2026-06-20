// AVL Tree Example for Smart City Traffic Data
class Node {
    int data;        // vehicle count
    String junction; // junction name
    Node left, right;
    int height;

    Node(int d, String j) {
        data = d;
        junction = j;
        height = 1;
    }
}

class AVLTree {
    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        System.out.println("Rotation: LL at " + y.junction);
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        System.out.println("Rotation: RR at " + x.junction);
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int data, String junction) {
        if (node == null) return new Node(data, junction);

        if (data < node.data)
            node.left = insert(node.left, data, junction);
        else if (data > node.data)
            node.right = insert(node.right, data, junction);
        else
            return node; // no duplicates

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // LL
        if (balance > 1 && data < node.left.data)
            return rightRotate(node);

        // RR
        if (balance < -1 && data > node.right.data)
            return leftRotate(node);

        // LR
        if (balance > 1 && data > node.left.data) {
            System.out.println("Rotation: LR at " + node.junction);
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && data < node.right.data) {
            System.out.println("Rotation: RL at " + node.junction);
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inOrderDesc(Node node) {
        if (node != null) {
            inOrderDesc(node.right);
            System.out.println(node.junction + " (" + node.data + " cars)");
            inOrderDesc(node.left);
        }
    }

    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        // Example traffic counts
        int[] counts = {800, 750, 700, 650, 600, 550, 500};
        String[] junctions = {"Junction-5", "Junction-2", "Junction-8", 
                              "Junction-10", "Junction-3", "Junction-7", "Junction-1"};

        for (int i = 0; i < counts.length; i++) {
            tree.root = tree.insert(tree.root, counts[i], junctions[i]);
        }

        System.out.println("\nTop crowded junctions (descending):");
        tree.inOrderDesc(tree.root);
    }
}
