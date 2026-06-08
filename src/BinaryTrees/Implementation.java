package BinaryTrees;

import static BinarySearchTree.CeilingInBST.ceilingInBST;
import static BinarySearchTree.CeilingInBST.ceilingInBSTRec;
import static BinarySearchTree.FloorInBST.floorInBSTRec;
import static BinarySearchTree.InsertInBST.InsertInBST;
import static BinarySearchTree.SearchInBST.searchInBST;
import static BinaryTrees.ChildSumProperty.childSumProperty;
import static BinaryTrees.ConstructBTreefromInorderandPreorder.Construct;
import static BinaryTrees.Diameter.diameter;
import static BinaryTrees.IterativePreorder.IterativePreorder2;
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
import static BinaryTrees.IterativePreorder.IterativePreorder2;


public class Implementation {
    public  static class Node{
        public int data;
        public Node left;
        public Node right;

        public Node(int data){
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
        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        root.left.left.left = new Node(10);
        root.left.left.right = new Node(25);

        root.right.right.left = new Node(75);
        root.right.right.right = new Node(90);
//        prettyPrint(root);
        root=ceilingInBSTRec(root,11);
        prettyPrint(root);
    }


}
