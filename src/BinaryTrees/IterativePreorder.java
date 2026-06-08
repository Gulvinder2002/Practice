package BinaryTrees;
import BinaryTrees.Implementation.Node;

import java.util.Stack;

public class IterativePreorder {
    public static void IterativePreorder(Node root){
        if(root==null)return;
        Stack<Node> st=new Stack<>();

        st.push(root);
        while(!st.isEmpty() ){
            Node curr=st.pop();
            System.out.print(curr.data+" ");
            if(curr.right!=null)st.push(curr.right);
            if(curr.left!=null)st.push(curr.left);
        }

    }
    public static void IterativePreorder2(Node root){
        if(root==null)return;
        Stack<Node> st=new Stack<>();
        st.push(root);
        Node curr=root;
        while(!st.isEmpty() ){
            while(curr!= null){
                System.out.print(curr.data+" ");
                if(curr.right!=null)st.push(curr.right);
                curr=curr.left;
            }
            curr=st.pop();
        }

    }

}
