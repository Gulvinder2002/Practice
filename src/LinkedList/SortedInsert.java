package LinkedList;
import LinkedList.Node;

public class SortedInsert {
    public static Node sortedinsert(Node head,int val){
        Node temp=new Node(val);
        if(head==null)return temp;
        if(head.val>val){
            temp.next=head;
            return temp;
        }
        Node curr=head;
        while(curr.next!=null&& curr.next.val<val ){
            curr=curr.next;
        }


            temp.next=curr.next;
            curr.next=temp;

        return head;
    }
}
