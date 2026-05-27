package BinaryTrees;
import BinaryTrees.Implementation.Node;
import static BinaryTrees.height.height;

public class Diameter {

    public static int diameter(Node root){
        if(root==null)return 0;

        int left=height(root.left);
        int right=height(root.right);
        int sum=left+right+1;
        return Math.max(Math.max(diameter(root.left),diameter(root.right)),sum);



    }
}
