package BinaryTrees;
import BinaryTrees.Implementation.Node;

import java.util.ArrayList;
import java.util.List;
import static BinaryTrees.height.height;

public class printBTree {
    public static void printTree(Node root, int space) {

        if (root == null)
            return;

        space += 5;

        // print right subtree first
        printTree(root.right, space);

        System.out.println();

        for (int i = 5; i < space; i++)
            System.out.print(" ");

        System.out.println(root.data);

        // print left subtree
        printTree(root.left, space);
    }
    public static void prettyPrint(Node root) {
        int h = height(root);
        int maxNodes = (int) Math.pow(2, h) - 1;

        List<Node> curr = new ArrayList<>();
        curr.add(root);

        for (int level = 1; level <= h; level++) {

            int spaces = (int) Math.pow(2, h - level);

            for (Node node : curr) {
                System.out.print(" ".repeat(spaces));

                if (node == null) {
                    System.out.print(" ");
                } else {
                    System.out.print(node.data);
                }

                System.out.print(" ".repeat(spaces));
            }

            System.out.println();

            List<Node> next = new ArrayList<>();

            for (Node node : curr) {
                if (node == null) {
                    next.add(null);
                    next.add(null);
                } else {
                    next.add(node.left);
                    next.add(node.right);
                }
            }

            curr = next;
        }
    }
}
