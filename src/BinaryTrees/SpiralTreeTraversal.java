package BinaryTrees;
import BinaryTrees.Implementation.Node;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

//import java.util.LinkedList;
//import java.util.Stack;

public class SpiralTreeTraversal {

    public static void spiralTreeTraversal(Node root){

        if(root ==null)return;
        Queue<Node> q=new LinkedList<>();
        Stack<Node> st= new Stack<>();
        q.offer(root);
        int turn=0;

        while(!q.isEmpty()){
            int size=q.size();
            if (turn == 0) {
                for(int i=0;i<size;i++){
                    Node curr=q.poll();
                    System.out.print(curr.data+" ");
                    if(curr.left!=null)q.add(curr.left);
                    if(curr.right!=null)q.add(curr.right);

                }
                turn =1;

                System.out.println();
            }
            else{
                for(int i=0;i<size;i++){
                    Node curr=q.poll();
                    st.push(curr);
                    if(curr.left!=null)q.add(curr.left);
                    if(curr.right!=null)q.add(curr.right);

                }
                turn=0;
                while(!st.isEmpty()){
                    System.out.print(st.pop().data+" ");
                }

                System.out.println();
            }


        }



    }
}