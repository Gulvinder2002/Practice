package BinaryTrees;
import BinaryTrees.Implementation.Node;

import java.util.Stack;

public class IterativeInorder {
    public static void IterativeInorder(Node root){
        if(root==null)return;
        Node curr=root;
        Stack<Node> st=new Stack<>();
        st.push(curr);
        while(!st.isEmpty()) {
            while (curr.left != null) {
                curr = curr.left;
                st.push(curr);

            }
            curr = st.pop();
            System.out.print(curr.data + " ");
            if (curr.right != null) {
                curr = curr.right;
                st.push(curr);
            }
        }

    }
}
