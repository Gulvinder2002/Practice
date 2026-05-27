package BinaryTrees;
import BinaryTrees.Implementation.Node;
import static BinaryTrees.height.height;

import static BinaryTrees.height.height;
import static java.lang.Math.abs;

public class BalancedBinaryTree {
    public static boolean BalancedBinaryTree(Node root){
        if(root==null)return true;

        int left=height(root.left);
        int right=height(root.right);


        int diff=abs(left-right);
        if(diff<=1&&BalancedBinaryTree(root.left)&&BalancedBinaryTree(root.right))return true;

        return false;
    }
}
