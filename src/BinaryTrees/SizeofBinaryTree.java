package BinaryTrees;
import static BinaryTrees.height.height;
public class SizeofBinaryTree {

    public static int sizeofBinaryTree(Implementation.Node root){

        if(root==null)return 0;
        return sizeofBinaryTree(root.left)+sizeofBinaryTree(root.right)+1;
    }
}
