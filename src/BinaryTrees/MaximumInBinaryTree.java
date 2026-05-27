package BinaryTrees;
import BinaryTrees.Implementation.Node;
public class MaximumInBinaryTree {

    public static int maximumInBinaryTree(Node root){
        if(root==null)return 0;
        int leftmax=maximumInBinaryTree(root.left);
        int rightmax=maximumInBinaryTree(root.right);
        int maxChild=Math.max(leftmax,rightmax);
        return Math.max(root.data,maxChild);

    }
}
