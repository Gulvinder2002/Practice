package BinaryTrees;

public class height {
    public static int height(Implementation.Node root){
        if(root==null)return 0;
        return Math.max(height(root.left),height(root.right))+1;
    }
}
