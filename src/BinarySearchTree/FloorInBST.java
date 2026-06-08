package BinarySearchTree;
import BinaryTrees.Implementation.Node;
public class FloorInBST {
     public static Node floorInBST(Node root,int x){
        Node res=null;
        while(root!=null){
            if(root.data==x)return root;
            else if(root.data>x)root=root.left;
            else{
                res=root;
                root=root.right;
            }
        }
        return res;


     }
    public static Node floorInBSTRec(Node root, int x) {
        if (root == null)
            return null;

        if (root.data == x)
            return root;

        if (root.data > x)
            return floorInBSTRec(root.left, x);

        // root.data < x
        Node rightFloor = floorInBSTRec(root.right, x);

        if (rightFloor != null)
            return rightFloor;

        return root;
    }
}
