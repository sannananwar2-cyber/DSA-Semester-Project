import java.util.LinkedList;
import java.util.Queue;
public class PatientBST {
    private static class BSTNode {
        Patient data;
        BSTNode left, right;
        BSTNode(Patient p) { this.data = p; }
    }
    private BSTNode root;
    public PatientBST() { root = null; }
    public void insert(Patient p) {
        root = insertRec(root, p);
    }
    private BSTNode insertRec(BSTNode node, Patient p) {
        if (node == null) return new BSTNode(p);
        if (p.getAge() < node.data.getAge())
            node.left  = insertRec(node.left,  p);
        else if (p.getAge() > node.data.getAge())
            node.right = insertRec(node.right, p);
        else {
            node.right = insertRec(node.right, p);
        }
        return node;
    }
    public void delete(String patientId) {
        root = deleteRec(root, patientId);
    }
    private BSTNode deleteRec(BSTNode node, String id) {
        if (node == null) return null;
        if (node.data.getId().equals(id)) {
            if (node.left  == null) return node.right;
            if (node.right == null) return node.left;
            BSTNode successor = node.right;
            while (successor.left != null) successor = successor.left;
            node.data  = successor.data;
            node.right = deleteRec(node.right, successor.data.getId());
        } else {
            node.left  = deleteRec(node.left,  id);
            node.right = deleteRec(node.right, id);
        }
        return node;
    }
    public void inOrderDisplay() {
        if (root == null) {
            System.out.println("  [BST] Tree is empty.");
            return;
        }
        System.out.println("  ── BST In-Order (Sorted by Age) ──");
        inOrderRec(root, new int[]{1});
    }
    private void inOrderRec(BSTNode node, int[] counter) {
        if (node == null) return;
        inOrderRec(node.left, counter);
        System.out.println("  " + counter[0]++ + ". " + node.data);
        inOrderRec(node.right, counter);
    }
    public void bfsDisplay() {
        if (root == null) {
            System.out.println("  [BFS] Tree is empty.");
            return;
        }
        System.out.println("  ── BST Level-by-Level (BFS) ──");
        Queue<BSTNode> queue = new LinkedList<>();
        queue.add(root);
        int level = 1;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            System.out.print("  Level " + level++ + ": ");
            for (int i = 0; i < levelSize; i++) {
                BSTNode curr = queue.poll();
                System.out.print("[" + curr.data.getName() + ", Age " + curr.data.getAge() + "] ");
                if (curr.left  != null) queue.add(curr.left);
                if (curr.right != null) queue.add(curr.right);
            }
            System.out.println();
        }
    }
    public Patient searchById(BSTNode node, String id) {
        if (node == null) return null;
        if (node.data.getId().equals(id)) return node.data;
        Patient left  = searchById(node.left,  id);
        return left != null ? left : searchById(node.right, id);
    }
    public BSTNode getRoot() { return root; }
}