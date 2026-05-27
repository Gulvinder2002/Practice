package LinkedList;

public class deletion {
    public static Node deleteFirst(Node head){
        if(head==null|| head.next==null)return null;
        Node temp=head.next;
        return temp;
    }
    public static Node deletetail(Node head){
        if(head==null|| head.next==null)return null;
        Node curr=head;
        while(curr.next.next!=null){
            curr=curr.next;
        }
        curr.next=null;
        return head;
    }
}
