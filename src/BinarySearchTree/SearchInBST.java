package BinarySearchTree;
import BinaryTrees.Implementation.Node;
public class SearchInBST {
    public static boolean searchInBST(Node root,int x){
        if(root==null)return false;
        else if(root.data==x)return true;
        else if(root.data>x)return searchInBST(root.left,x);
        else  return searchInBST(root.right,x);

    }
}
