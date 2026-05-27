package BinaryTrees;
import BinaryTrees.Implementation.Node;

import java.util.LinkedList;
import java.util.Queue;

public class completeBinaryTree {

    public static boolean isCompleteBinaryTree(Node root){
        if(root==null)return true;
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        boolean isNullFound=false;

        while(!q.isEmpty()){
            Node curr=q.poll();
            if(curr==null){
                isNullFound=true;
            }
            else{
                if(isNullFound){
                    return false;
                }
                q.add(curr.left);
                q.add(curr.right);
            }
        }
        return true;

    }
    public static double countCompleteBinaryTree(Node root){
        int lh=0;
        int rh=0;
        Node curr=root;
        while(curr!=null){
            lh++;
            curr=curr.left;
        }
        curr=root;
        while(curr!=null){
            rh++;
            curr=curr.right;
        }
        if(rh==lh){
            return Math.pow(2,lh)-1;
        }
        return 1+countCompleteBinaryTree(root.left)+countCompleteBinaryTree(root.right);
    }
}
