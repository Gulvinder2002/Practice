package BinaryTrees;

import BinaryTrees.Implementation.Node;

import java.util.LinkedList;
import java.util.Queue;

public class LeftViewofBinaryTree {
    public static void leftView(Node root){
        if(root==null)return;
        LinkedList<Node> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                Node front=q.pop();
                if(i==0){
                    System.out.println(front.data);
                }
                if(front.left!=null)q.offer(front.left);
                if(front.right!=null)q.offer(front.right);
            }

        }
    }
//    int maxlevel=0;
    public static void leftView2(Node root,int level,int maxlevel){
        if(root==null)return;
        if(maxlevel<level){
            System.out.println(root.data);
            maxlevel=level;
        }
        leftView2(root.left,level+1,maxlevel);
        leftView2(root.right,level+1,maxlevel);
    }
}
