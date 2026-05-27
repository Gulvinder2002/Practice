package LinkedList;

public class MiddleLL {
    public static Node findMiddle(Node head){
        if(head==null)return null;
        int cnt=0;
        Node curr=head;
        while(curr!=null){
            curr=curr.next;
            cnt++;
        }
        int x=cnt/2;
        curr=head;
        for(int i=0;i<x;i++){
            curr=curr.next;
        }

        return curr;
    }
    public static Node findMiddleeff(Node head){
        if(head==null)return null;
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}
