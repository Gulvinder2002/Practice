package BinarySearchTree;
import BinaryTrees.Implementation.Node;
public class InsertInBST {
    public static Node InsertInBST(Node root,int x){
        Node temp=new Node(x);
        if(root==null)return temp;
        if(root.data>x)root.left=InsertInBST(root.left,x);
        else root.right=InsertInBST(root.right,x);
        return root;

    }
}
