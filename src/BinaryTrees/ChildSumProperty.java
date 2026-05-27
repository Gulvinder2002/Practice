package BinaryTrees;
import BinaryTrees.Implementation.Node;
public class ChildSumProperty {
    public static boolean childSumProperty(Node root){
        if(root==null)return true;
        if(root.left==null&&root.right==null)return true;

        return (childSumProperty(root.left)&& childSumProperty(root.right)&& (root.left.data+root.right.data<=root.data));

    }
}
