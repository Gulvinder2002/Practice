package BinaryTrees;

import static BinaryTrees.ChildSumProperty.childSumProperty;
import static BinaryTrees.ConstructBTreefromInorderandPreorder.Construct;
import static BinaryTrees.Diameter.diameter;
import static BinaryTrees.LCA.lca;
//import static BinaryTrees.completeBinaryTree.completeBinaryTree;
import static BinaryTrees.LeftViewofBinaryTree.leftView;
import static BinaryTrees.LeftViewofBinaryTree.leftView2;
import static BinaryTrees.MaximumInBinaryTree.maximumInBinaryTree;
import static BinaryTrees.SizeofBinaryTree.sizeofBinaryTree;
import static BinaryTrees.SpiralTreeTraversal.spiralTreeTraversal;
import static BinaryTrees.Traversal.*;
import static BinaryTrees.completeBinaryTree.countCompleteBinaryTree;
import static BinaryTrees.completeBinaryTree.isCompleteBinaryTree;
import static BinaryTrees.height.height;
import static BinaryTrees.BalancedBinaryTree.BalancedBinaryTree;
import static BinaryTrees.MaximumWidth.MaximumWidth;
import static BinaryTrees.printBTree.prettyPrint;
import static BinaryTrees.printBTree.printTree;


public class Implementation {
    public  static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            right=null;
            left=null;
        }
    }

    public Implementation() {
//        int[] in = {40, 20, 60, 50, 70, 10, 80, 100, 30};
//
//        int[] pre = {10, 20, 40, 50, 60, 70, 30, 80, 100};
//        Node root=Construct(in,pre,0,in.length-1);
//        prettyPrint(root);
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        root.left.left.left = new Node(8);
        root.left.left.right = new Node(9);

        root.left.right.left = new Node(10);
        root.left.right.right = new Node(11);

        root.right.left.left = new Node(12);
        root.right.left.right = new Node(13);

        root.right.right.left = new Node(14);
        root.right.right.right = new Node(15);
        spiralTreeTraversal(root);
    }


}
