package BinaryTrees;
import BinaryTrees.Implementation.Node;

import java.util.ArrayList;
import java.util.List;

public class LCA {

    public static boolean findPath(Node root,int n1,ArrayList<Integer> ls){
        if(root==null)return false;
        ls.add(root.data);
        if(root.data==n1){
            return true;
        }
        if(findPath(root.left,n1,ls)|| findPath(root.right,n1,ls))return true;
        ls.remove(ls.size()-1);
        return false;
    }
    public static int lca(Node root,int n1,int n2){
//        if(root==null)return;

        ArrayList<Integer> ls= new ArrayList<>();
        ArrayList<Integer> ls2= new ArrayList<>();
        int res=0;
        if(findPath(root,n1, ls)!=false && findPath(root,n2,ls2)!=false){
            res=ls.get(0);
        }

        for(int i=0;i<ls.size()-1 && i<ls2.size()-1;i++){
            if(ls.get(i+1)==ls2.get(i+1)){
                res=ls.get(i+1);
            }

        }
        return res;
    }

    public static Node lca2(Node root, int n1,int n2){
        if(root==null)return null;
        if(root.data==n1|| root.data==n2)return root;
        Node leftlca=lca2(root.left,n1,n2);
        Node rightlca=lca2(root.right,n1,n2);
        if(leftlca!=null&& rightlca!=null){
            return root;
        }
        if(leftlca!=null)return leftlca;
        else return rightlca;
    }
}
