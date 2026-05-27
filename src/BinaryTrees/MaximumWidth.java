package BinaryTrees;

import java.util.LinkedList;

import static java.sql.Types.INTEGER;

public class MaximumWidth {
    public static int MaximumWidth(Implementation.Node root){
        if(root==null)return 0;
        LinkedList<Implementation.Node> q=new LinkedList<>();
        q.offer(root);
        int maxwidth=Integer.MIN_VALUE;
        while(!q.isEmpty()){
            int size=q.size();
            maxwidth=Math.max(size,maxwidth);
            for(int i=0;i<size;i++){
                Implementation.Node front=q.pop();
                if(front.left!=null)q.offer(front.left);
                if(front.right!=null)q.offer(front.right);
            }

        }
        return maxwidth;
    }
}
