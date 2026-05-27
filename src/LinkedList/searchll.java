package LinkedList;

public class searchll {
    public static int find(int val, Node head){

        int cnt=1;
        Node curr=head;
        while(curr!=null){

            if(curr.val==val){
                return cnt;
            }
            else{
                cnt++;
                curr=curr.next;
            }


        }
        return -1;

    }
    public static int recursivesearch(Node head,int val){
        if(head==null)return -1;
        if(head.val==val)return 1;
        int x=recursivesearch(head.next,val);
        if(x==-1)return -1;
        return x+1;

    }
}
