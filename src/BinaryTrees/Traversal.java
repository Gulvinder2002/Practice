package BinaryTrees;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Traversal {
    public static void inorder(Implementation.Node root){

        if(root==null)return;
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    public static void preorder(Implementation.Node root){

        if(root==null)return;
        System.out.println(root.data);
        preorder(root.left);
        preorder(root.right);
    }
    public static void postorder(Implementation.Node root){

        if(root==null)return;
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data);
    }
    public static void printnodesatKdistance(Implementation.Node root,int k){
        if(root==null)return;
        if(k==0)System.out.println(root.data);
        printnodesatKdistance(root.left,k-1);
        printnodesatKdistance(root.right,k-1);

    }

    public static void levelOrderTraversal(Implementation.Node root) {
        LinkedList<Implementation.Node> que=new LinkedList<>();
        que.offer(root);
        que.offer(null);
        while(que.size()>1){
            Implementation.Node front=que.pop();
            if(front==null){
                System.out.println();
                que.offer(null);
                continue;
            }
            System.out.print(front.data+" ");
            if(front.left!=null)que.offer(front.left);
            if(front.right!=null)que.offer(front.right);
        }
    }
    public static void levelOrderTraversal2(Implementation.Node root) {
        LinkedList<Implementation.Node> que=new LinkedList<>();
        que.offer(root);

        while(!que.isEmpty()){
            int size=que.size();
            for(int i=0;i<size;i++){
                Implementation.Node front= que.pop();
                System.out.print(front.data+" ");
                if(front.left!=null)que.offer(front.left);
                if(front.right!=null)que.offer(front.right);

            }
            System.out.println();
        }

    }

}
