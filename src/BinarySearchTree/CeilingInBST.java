package BinarySearchTree;
import BinaryTrees.Implementation.Node;
public class CeilingInBST {
    public static Node ceilingInBST(Node root, int x){
        Node res=null;
        while(root!=null){
            if(root.data==x)return root;
            else if(root.data<x)root=root.right;
            else{
                res=root;
                root=root.left;
            }
        }
        return res;

    }
    public static Node ceilingInBSTRec(Node root, int x) {
        if (root == null)
            return null;

        if (root.data == x)
            return root;

        if (root.data < x)
            return ceilingInBSTRec(root.right, x);

        Node leftCeil = ceilingInBSTRec(root.left, x);

        return (leftCeil != null) ? leftCeil : root;
    }
}
