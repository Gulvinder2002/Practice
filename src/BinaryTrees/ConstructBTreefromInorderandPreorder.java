package BinaryTrees;
import BinaryTrees.Implementation.Node;
public class ConstructBTreefromInorderandPreorder {
    static int preIndex=0;
    public static Node Construct(int in[],int pre[],int is,int ie){

        if(is>ie)return null;
        Node root=new Node(pre[preIndex++]);
        int index=-1;
        for(int i=0;i<in.length;i++){
            if(root.data==in[i]){
                index=i;
                break;
            }

        }
        root.left=Construct(in,pre,is,index-1);
        root.right=Construct(in,pre,index+1,ie);
        return root;


    }
}
